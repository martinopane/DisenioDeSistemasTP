package presentacion.Api.publica;

import graphql.ExecutionInput;
import graphql.ExecutionResult;
import graphql.GraphQL;
import graphql.schema.GraphQLSchema;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.SchemaGenerator;
import graphql.schema.idl.SchemaParser;
import graphql.schema.idl.TypeDefinitionRegistry;
import io.javalin.http.Context;
import modelo.Colecciones.Coleccion;
import modelo.Colecciones.Hecho;
import modelo.Colecciones.Origen;
import modelo.Colecciones.Contribuyente;
import modelo.Colecciones.Fuentes.Fuente;
import persistencia.RepositorioColecciones;
import persistencia.RepositorioHechos;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Scanner;

import static graphql.schema.idl.TypeRuntimeWiring.newTypeWiring;

public class GraphQLController {

    private final GraphQL graphQL;
    private final RepositorioHechos repo = RepositorioHechos.getInstancia();
    private final RepositorioColecciones repoColecciones = RepositorioColecciones.get();


    public GraphQLController() throws IOException {
        URL url = getClass().getResource("/schema.graphqls");
        if (url == null) throw new RuntimeException("No se encontró schema.graphqls");

        String schema = new Scanner(url.openStream(), StandardCharsets.UTF_8).useDelimiter("\\A").next();

        SchemaParser schemaParser = new SchemaParser();
        TypeDefinitionRegistry typeDefinitionRegistry = schemaParser.parse(schema);

        RuntimeWiring runtimeWiring = buildRuntimeWiring();

        SchemaGenerator schemaGenerator = new SchemaGenerator();
        GraphQLSchema graphQLSchema = schemaGenerator.makeExecutableSchema(typeDefinitionRegistry, runtimeWiring);
        this.graphQL = GraphQL.newGraphQL(graphQLSchema).build();
    }

    private RuntimeWiring buildRuntimeWiring() {
        return RuntimeWiring.newRuntimeWiring()
                // 1. Configuración de Consultas (Query)
                .type(newTypeWiring("Query")
                        .dataFetcher("hechos", env -> {
                            String categoria = env.getArgument("categoria");
                            String prov = env.getArgument("provincia");
                            String origenStr = env.getArgument("origen");
                            Boolean soloRegistrados = env.getArgument("soloRegistrados");

                            String fDesdeStr = env.getArgument("fechaDesde");
                            String fHastaStr = env.getArgument("fechaHasta");
                            LocalDate fDesde = (fDesdeStr != null && !fDesdeStr.isEmpty()) ? LocalDate.parse(fDesdeStr) : null;
                            LocalDate fHasta = (fHastaStr != null && !fHastaStr.isEmpty()) ? LocalDate.parse(fHastaStr) : null;

                            Origen origen = null;
                            if (origenStr != null) {
                                try { origen = Origen.valueOf(origenStr); } catch (Exception e) {}
                            }

                            return repo.buscarConFiltros(
                                    categoria, null, null, fDesde, fHasta,
                                    null, null, prov, null, origen, soloRegistrados
                            );
                        })
                        .dataFetcher("hecho", env -> {
                            String id = env.getArgument("id");
                            return repo.obtenerPorId(Long.parseLong(id));
                        })
                        .dataFetcher("coleccion", env -> {
                            String handle = env.getArgument("handle");
                            System.out.println("BUSCANDO COLECCION handle=" + handle);
                            Coleccion col = repoColecciones.getColeccion(handle).orElse(null);
                            System.out.println("COLECCION ENCONTRADA? " + (col != null));
                            return col;
                        })
                )
                // 2. Configuración del Tipo Hecho
                .type(newTypeWiring("Hecho")
                        .dataFetcher("fechaHecho", env -> {
                            Hecho h = env.getSource();
                            return h.getFechaHecho() != null ? h.getFechaHecho().toString() : null;
                        })
                        .dataFetcher("fechaCarga", env -> {
                            Hecho h = env.getSource();
                            return h.getFechaCarga() != null ? h.getFechaCarga().toString() : null;
                        })
                        .dataFetcher("autor", env -> {
                            Hecho h = env.getSource();
                            if (Boolean.TRUE.equals(h.getAnonimo())) {
                                return "Anónimo";
                            } else if (h.getContribuyente() != null) {
                                return h.getContribuyente().getNombre() + " " + h.getContribuyente().getApellido();
                            } else {
                                return "@" + (h.getOrigen() != null ? h.getOrigen().toString() : "Desconocido");
                            }
                        })
                )
                // 3. FIX: Mapeo de campos faltantes en Contribuyente
                .type(newTypeWiring("Contribuyente")
                        .dataFetcher("email", env -> null)
                        .dataFetcher("nombreUsuario", env -> null)
                )
                // 4. FIX: Mapeo de Fuente (tipoFuente y nombre)
                .type(newTypeWiring("Fuente")
                        .dataFetcher("tipoFuente", env -> {
                            Fuente f = env.getSource();
                            return f.getTipoFuente() != null ? f.getTipoFuente().toString() : null;
                        })
                        .dataFetcher("nombre", env -> {
                            Fuente f = env.getSource();
                            // Si hay tipo, devolvemos el tipo como nombre, si no "Externa"
                            return f.getTipoFuente() != null ? f.getTipoFuente().toString() : "Externa";
                        })
                )
                .type(newTypeWiring("Coleccion")
                        .dataFetcher("hechos", env -> {
                            Coleccion c = env.getSource();

                            System.out.print("Size: " + c.getHechos().size());

                            String categoria = env.getArgument("categoria");
                            String provincia = env.getArgument("provincia");

                            String fDesdeStr = env.getArgument("fechaDesde");
                            String fHastaStr = env.getArgument("fechaHasta");

                            LocalDate fDesde = fDesdeStr != null ? LocalDate.parse(fDesdeStr) : null;
                            LocalDate fHasta = fHastaStr != null ? LocalDate.parse(fHastaStr) : null;

                            return c.getHechos().stream()
                                    .filter(h -> categoria == null || h.getCategoria().getNombre().equalsIgnoreCase(categoria))
                                    .filter(h -> {
                                        if (provincia == null) return true;
                                        if (h.getUbicacion() == null) return false;
                                        if (h.getUbicacion().getProvincia() == null) return false;

                                        return h.getUbicacion()
                                                .getProvincia()
                                                .toLowerCase()
                                                .contains(provincia.toLowerCase());
                                    })
                                    .filter(h -> fDesde == null || !h.getFechaHecho().isBefore(fDesde))
                                    .filter(h -> fHasta == null || !h.getFechaHecho().isAfter(fHasta))
                                    .toList();
                        })
                )

                .build();
    }

    public void handle(Context ctx) {
        try {
            Map<String, Object> body = ctx.bodyAsClass(Map.class);
            String query = (String) body.get("query");
            Map<String, Object> variables = (Map<String, Object>) body.get("variables");

            System.out.println("QUERY:");
            System.out.println(query);
            System.out.println("VARIABLES:");
            System.out.println(variables);

            if (variables == null) variables = Map.of();

            ExecutionInput executionInput = ExecutionInput.newExecutionInput()
                    .query(query)
                    .variables(variables)
                    .build();

            ExecutionResult executionResult = graphQL.execute(executionInput);

            if (!executionResult.getErrors().isEmpty()) {
                System.out.println("❌ Errores GraphQL: " + executionResult.getErrors());
            }

            ctx.json(executionResult.toSpecification());
        } catch (Exception e) {
            e.printStackTrace();
            ctx.status(500).result("Error interno GraphQL");
        }
    }
}