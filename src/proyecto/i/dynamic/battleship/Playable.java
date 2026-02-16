package proyecto.i.dynamic.battleship;


public interface Playable {

    void  empezarJuego();
    void terminarJuego();
    
    boolean jugarTurno(int row, int col);
    boolean isGameOver();
    
}
