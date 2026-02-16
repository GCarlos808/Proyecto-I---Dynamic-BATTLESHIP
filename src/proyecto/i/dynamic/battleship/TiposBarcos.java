package proyecto.i.dynamic.battleship;

public enum TiposBarcos {

    PORTAAVIONES ("PA", "Portaaviones", 5),
    ACORAZADO    ("AZ", "Acorazado",    4),
    SUBMARINO    ("SM", "Submarino",    3),
    DESTRUCTOR   ("DT", "Destructor",   2);
    
    private final String codigo;
    private final String nombre;
    private final int tamaño;
    
    TiposBarcos(String codigo, String nombre, int tamaño){
        this.codigo = codigo;
        this.nombre = nombre;
        this.tamaño = tamaño;
    }
    
    public String getCodigo(){
        return codigo;
    }
    
    public String getNombre(){
        return nombre;
    }
    
    public int getTamaño(){
        return tamaño;
    }
    
    public static TiposBarcos porCodigo(String codigo) {
        for (TiposBarcos tipo : values()) {
            if (tipo.codigo.equalsIgnoreCase(codigo)) {
                return tipo;
            }
        }
        
        return null;
    }
    
    public String toString(){
        return nombre + " (" + codigo + ")";
    }
}