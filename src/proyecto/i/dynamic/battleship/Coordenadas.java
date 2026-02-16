package proyecto.i.dynamic.battleship;

public class Coordenadas {

    private int xCord;
    private int yCord;
    
    public Coordenadas(){
        xCord = 1;
        yCord = 1;
    }
    
    public Coordenadas (int x, int y){
        xCord = x;
        yCord = y;
    }
    
    public int getX() {
    return xCord;
    }
    public int getY() {
    return yCord;
    }
    
    @Override
    public String toString(){
        return "[" +xCord + ", " +yCord + "]";
    }
}