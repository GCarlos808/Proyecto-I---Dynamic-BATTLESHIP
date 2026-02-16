package proyecto.i.dynamic.battleship;


public enum Dificultad {

    EASY   (5, "Easy"),
    NORMAL (4, "Normal"),
    EXPERT (2, "Expert"),
    GENIUS (1, "Genius");
    
    protected final int barcosPermitidos;
    protected final String display;
    
    Dificultad (int barcosPermitidos, String display){
        this.barcosPermitidos = barcosPermitidos;
        this.display = display;
    }
    
    public int getBarcosPermitidos(){
        return barcosPermitidos;
    }
    
    public String getDisplay(){
        return display;   
    }
    
    public String toString(){
        return display + "(" + barcosPermitidos + " barcos)";
    }
}
