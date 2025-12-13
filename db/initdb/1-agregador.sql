USE agregador;

-- ... (tablas anteriores sin cambios: ubicaciones, categorias, etiquetas, fuentes, EstadoSolicitud, contribuyente, roles, permisos) ...
-- (Solo copio la parte de hechos y las anteriores necesarias para contexto si quieres,
-- pero aquí te dejo el script completo de las tablas principales modificado)

-- 2. TABLAS INDEPENDIENTES
CREATE TABLE IF NOT EXISTS ubicaciones (
                                           id_ubicacion bigint not null auto_increment,
                                           latitud float(53),
                                           localidad varchar(255),
                                           longitud float(53),
                                           pais varchar(255),
                                           provincia varchar(255),
                                           primary key (id_ubicacion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS categorias (
                                          id bigint not null auto_increment,
                                          nombre varchar(255) not null,
                                          primary key (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS etiquetas (
                                         id bigint not null auto_increment,
                                         nombreEtiqueta varchar(255),
                                         primary key (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS fuentes (
                                       id bigint not null auto_increment,
                                       tipoFuente enum ('ESTATICA','DINAMICA','PROXY'),
                                       url varchar(255) unique,
                                       reprocesar BOOLEAN DEFAULT false,
                                       primary key (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS EstadoSolicitud (
                                               id bigint not null auto_increment,
                                               estado_solicitud varchar(31) not null,
                                               primary key (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS contribuyente (
                                             id_contribuyente bigint not null auto_increment,
                                             nombre varchar(255) not null,
                                             apellido varchar(255) not null,
                                             fecha_nacimiento date not null,
                                             primary key (id_contribuyente)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS roles (
                                     id bigint not null auto_increment,
                                     nombre varchar(50) not null unique,
                                     primary key (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS permisos (
                                        id bigint not null auto_increment,
                                        nombre varchar(100) not null unique,
                                        primary key (id)
) engine=InnoDB;

-- 3. TABLAS PRINCIPALES
CREATE TABLE IF NOT EXISTS cuentas (
                                       id_usuario bigint not null auto_increment,
                                       keycloak_id varchar(255) unique,
                                       email varchar(255),
                                       nombre_usuario varchar(255) not null unique,
                                       password_hash varchar(255),
                                       defaultAnonimo bit,
                                       esAdmin bit,
                                       id_contribuyente bigint not null unique,
                                       primary key (id_usuario),
                                       foreign key (id_contribuyente) references contribuyente (id_contribuyente)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS coleccion (
                                         id_coleccion bigint not null auto_increment,
                                         titulo varchar(255),
                                         descripcion varchar(255),
                                         handle varchar(255) unique,
                                         tipo_consenso varchar(255),
                                         id_usuario bigint,
                                         primary key (id_coleccion),
                                         foreign key (id_usuario) references cuentas (id_usuario)
) engine=InnoDB;


CREATE TABLE IF NOT EXISTS hechos (
                                      id bigint not null auto_increment,
                                      titulo varchar(255),
                                      descripcion TEXT,
                                      fecha_carga date,
                                      fecha_hecho date,
                                      origen enum ('CARGA_MANUAL','DATASET','CONTRIBUYENTE'),
                                      anonimo bit,
                                      categoria_id bigint,
                                      fuente_id bigint,
                                      ubicacion_id bigint,
                                      contribuyente_id bigint,
                                      visible BOOLEAN DEFAULT TRUE,
                                      estado ENUM('PENDIENTE', 'ACEPTADA', 'ACEPTADA_CON_SUGERENCIA', 'RECHAZADA') DEFAULT 'PENDIENTE',
                                      comentario_revision TEXT,
                                      primary key (id),
                                      foreign key (categoria_id) references categorias (id),
                                      foreign key (fuente_id) references fuentes (id),
                                      foreign key (ubicacion_id) references ubicaciones (id_ubicacion),
                                      foreign key (contribuyente_id) references contribuyente (id_contribuyente)
) engine=InnoDB;


CREATE TABLE IF NOT EXISTS contenido_multimedia (
                                                    id bigint not null auto_increment,
                                                    hecho_id bigint not null,
                                                    nombre_archivo varchar(255),
                                                    tipo_mime varchar(255),
                                                    url_referencia varchar(255),
                                                    fechaSubida datetime(6),
                                                    datos LongBlob,
                                                    primary key (id),
                                                    foreign key (hecho_id) references hechos (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS solicitudes_eliminacion (
                                                       id integer not null auto_increment,
                                                       descripcion TEXT,
                                                       fecha_solicitud date not null,
                                                       fecha_resolucion date,
                                                       estado_id bigint unique,
                                                       hecho_id bigint not null,
                                                       id_solicitante bigint,
                                                       resuelto_por_id bigint,
                                                       primary key (id),
                                                       foreign key (estado_id) references EstadoSolicitud (id),
                                                       foreign key (hecho_id) references hechos (id),
                                                       foreign key (id_solicitante) references cuentas (id_usuario),
                                                       foreign key (resuelto_por_id) references cuentas (id_usuario)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS cuenta_roles (
                                            cuenta_id bigint not null,
                                            rol_id bigint not null,
                                            primary key (cuenta_id, rol_id),
                                            foreign key (cuenta_id) references cuentas (id_usuario),
                                            foreign key (rol_id) references roles (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS rol_permisos (
                                            rol_id bigint not null,
                                            permiso_id bigint not null,
                                            primary key (rol_id, permiso_id),
                                            foreign key (rol_id) references roles (id),
                                            foreign key (permiso_id) references permisos (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS hecho_coleccion (
                                               hecho_id bigint not null,
                                               coleccion_id bigint not null,
                                               foreign key (hecho_id) references hechos (id),
                                               foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS hecho_coleccion_consensuado (
                                                           coleccion_id bigint not null,
                                                           hecho_id bigint not null,
                                                           foreign key (coleccion_id) references coleccion (id_coleccion),
                                                           foreign key (hecho_id) references hechos (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS hecho_etiqueta (
                                              hecho_id bigint not null,
                                              etiqueta_id bigint not null,
                                              foreign key (hecho_id) references hechos (id),
                                              foreign key (etiqueta_id) references etiquetas (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS hecho_contenido (
                                               hecho_id bigint not null,
                                               contenido_id bigint not null,
                                               primary key (hecho_id, contenido_id),
                                               foreign key (hecho_id) references hechos (id),
                                               foreign key (contenido_id) references contenido_multimedia (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS coleccion_fuente (
                                               coleccion_id bigint not null,
                                               fuente_id bigint not null,
                                               primary key (coleccion_id, fuente_id),
                                               foreign key (coleccion_id) references coleccion (id_coleccion),
                                               foreign key (fuente_id) references fuentes (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS HechoDinamico (
                                             id bigint not null,
                                             estadoHecho tinyint,
                                             sugerencia varchar(255),
                                             contribuyente_id_contribuyente bigint,
                                             Administrador_id_usuario bigint,
                                             primary key (id),
                                             foreign key (id) references hechos (id)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioCategoria (
                                                 id bigint not null,
                                                 coleccion_id bigint,
                                                 categoria varchar(255),
                                                 primary key (id),
                                                 foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioFechaHecho (
                                                  id bigint not null,
                                                  coleccion_id bigint,
                                                  fechaMinima date,
                                                  fechaMaxima date,
                                                  primary key (id),
                                                  foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioOrigen (
                                              id bigint not null,
                                              coleccion_id bigint,
                                              origen tinyint check (origen between 0 and 2),
                                              primary key (id),
                                              foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioFechaCarga (
                                                  id bigint not null,
                                                  coleccion_id bigint,
                                                  fechaMinima date,
                                                  fechaMaxima date,
                                                  primary key (id),
                                                  foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioTitulo (
                                              id bigint not null,
                                              coleccion_id bigint,
                                              titulo varchar(255),
                                              primary key (id),
                                              foreign key (coleccion_id) references coleccion (id_coleccion)
) engine=InnoDB;

CREATE TABLE IF NOT EXISTS CriterioUbicacion (
                                                 id bigint not null,
                                                 coleccion_id bigint,
                                                 ubicacion_id bigint,
                                                 primary key (id),
                                                 foreign key (coleccion_id) references coleccion (id_coleccion),
                                                 foreign key (ubicacion_id) references ubicaciones (id_ubicacion)
) engine=InnoDB;

CREATE SEQUENCE IF NOT EXISTS CriterioDePertenencia_SEQ start with 1 increment by 50 nocache;