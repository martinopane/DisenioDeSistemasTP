package modelo.Agregador;

import modelo.Colecciones.Hecho;
import java.util.List;
import javax.persistence.Entity;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.OneToMany;
import javax.persistence.OneToOne;

import java.util.ArrayList;

public class ConexionCargadores {
    public ArrayList<Hecho> obtenerHechosEstatica(){
        return null;
    }

    public ArrayList<Hecho> obtenerHechosDinamica(){
        return null;
    }

    public ArrayList<Hecho> obtenerHechosProxy(){
        return null;
    }
}
