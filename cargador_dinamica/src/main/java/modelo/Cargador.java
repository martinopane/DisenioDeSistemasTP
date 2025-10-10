package modelo;

import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.ManyToOne;

@Entity
public class Cargador {
    @Id
    @GeneratedValue

    private String id;
    private Date fechaUltimaConsulta;
    private ConexionBD conexionBD;

    public Cargador(String id, ConexionBD conexionBD) {
        this.id = id;
        this.conexionBD = conexionBD;
        this.fechaUltimaConsulta = null;
    }

    public Map<String, Object> devolverHechos() {
        this.fechaUltimaConsulta = new Date();
        List<?> hechos = conexionBD.obtenerHechos();

        Map<String, Object> resultado = new HashMap<>();
        for (int i = 0; i < hechos.size(); i++) {
            resultado.put("hecho_" + (i + 1), hechos.get(i));
        }
        return resultado;
    }


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public Date getFechaUltimaConsulta() {
        return fechaUltimaConsulta;
    }

    public ConexionBD getConexionBD() {
        return conexionBD;
    }

    public void setConexionBD(ConexionBD conexionBD) {
        this.conexionBD = conexionBD;
    }
}

