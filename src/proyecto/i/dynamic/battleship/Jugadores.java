package proyecto.i.dynamic.battleship;

import java.text.SimpleDateFormat;
import java.util.Calendar;


public abstract class Jugadores {

    protected String id;
    protected Calendar fechaCreacion;
    
    public Jugadores(){
        this.fechaCreacion = Calendar.getInstance();
        this.id = generarID();
    }
    
    protected abstract String generarID();
    protected abstract String getInfo();
    
    public String getFormattedDate() {
        SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy HH:mm");
        return sdf.format(fechaCreacion.getTime());
    }
    public String getID(){
        return id;
    }
    
    public Calendar getFechaCreacion(){
        return fechaCreacion;
    }
    
    
}