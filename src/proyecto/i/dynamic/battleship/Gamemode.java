
package proyecto.i.dynamic.battleship;

public enum Gamemode {
    
    ARCADE   ("Arcade", false),
    TUTORIAL ("Tutorial", true);
    
    protected final String display;
    protected final boolean mostrarBarcos;
    
    Gamemode (String display, boolean mostrarBarcos){
        this.display = display;
        this.mostrarBarcos = mostrarBarcos;
    }
    
    public boolean getVisibilidad(){
        return mostrarBarcos;
    }
    
    public String getDisplay(){
        return display;   
    }
    
    public String toString(){
        return display;
    }
}
