package proyecto.i.dynamic.battleship;


public class Barco {

    private TiposBarcos tipo;
    private int golpes;
    private boolean hundido;
    private char direccion;
    
    public Barco (TiposBarcos tipo){
        this.tipo = tipo;
        this.golpes = 0;
        this.hundido = false;
        this.direccion = 'S';
    }
    
    public boolean hit(){
       golpes++;
        if (golpes >= tipo.getTamaño()) {
            hundido = true;
            return true;
        }
        return false;
    }
    
    public boolean estaHundido(){
        return hundido;
    }
    
    public int getGolpesRestantes(){
        return tipo.getTamaño() - golpes;
    }
    
    public void reset(){
        this.golpes = 0;
        this.hundido = false;
    }
    
    
    public TiposBarcos getTipo(){
        return tipo;
    }
    
    public int getGolpes(){
        return golpes;
    }
    
    public int getTamaño(){
        return tipo.getTamaño();
    }

    public String getCodigo() {
        return tipo.getCodigo();
    }

    public char getDireccion() {
        return direccion;
    }

    public void setDireccion(char direccion) {
        this.direccion = direccion;
    }
    
    
    public String toString(){
        return tipo.getNombre() + " (" + golpes + "/" + tipo.getTamaño() + ")";
    }
   
}
