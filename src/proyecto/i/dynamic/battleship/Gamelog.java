package proyecto.i.dynamic.battleship;

import java.util.Calendar;
import java.text.SimpleDateFormat;

public class Gamelog {
    
    private String    ganador;
    private String    perdedor;
    private Dificultad dificultad;
    private boolean   fueRetiro;
    private String    fecha;
    
    public Gamelog(String ganador, String perdedor, Dificultad dificultad, boolean fueRetiro) {
        this.ganador     = ganador;
        this.perdedor    = perdedor;
        this.dificultad  = dificultad;
        this.fueRetiro   = fueRetiro;
        
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        this.fecha = sdf.format(Calendar.getInstance().getTime());
    }
   
    public String getDescripcion() {
        String motivo = fueRetiro
                ? perdedor + " se retiró"
                : ganador  + " hundió todos los barcos de " + perdedor;
        return "[" + fecha + "] " + motivo + " | Dificultad: " + dificultad.getDisplay();
    }
    
    public String getGanador()    { return ganador;    }
    public String getPerdedor()   { return perdedor;   }
    public Dificultad getDificultad() { return dificultad; }
    public boolean    getFueRetiro()  { return fueRetiro;  }
    public String     getFecha()      { return fecha;       }
    
    @Override
    public String toString() {
        return getDescripcion();
    }
}