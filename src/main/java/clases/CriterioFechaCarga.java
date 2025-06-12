package clases;

import java.time.LocalDate;

public class CriterioFechaCarga {

    private LocalDate fechaMinima;
    private LocalDate fechaMaxima;

    public  boolean cumpleCriterio (Hecho hecho){
       return true;
    }

}
