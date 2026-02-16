package proyecto.i.dynamic.battleship;

public class Player extends Jugadores{

    private String   username;
    private String   password;
    private int      puntos;
    private String[] gameLogs;
    private int      logCount;

    private static int playerCounter = 0;

    public Player(String username, String password) {
        super();
        this.username = username;
        this.password = password;
        this.puntos   = 0;
        this.gameLogs = new String[10];
        this.logCount = 0;
        playerCounter++;
    }
    
    @Override
    protected String generarID() {
        return "P" + String.format("%04d", playerCounter);
    }
    
    @Override
    public String getInfo() {
        return String.format("ID: %s | Usuario: %s | Puntos: %d | Creado: %s",
                id, username, puntos, getFormattedDate());
    }
    
    public void addGameLog(String log) {
        if (logCount < 10) {
            for (int i = Math.min(logCount, 9); i > 0; i--) {
                gameLogs[i] = gameLogs[i - 1];
            }
            gameLogs[0] = log;
            logCount++;
        } else {
            for (int i = 9; i > 0; i--) {
                gameLogs[i] = gameLogs[i - 1];
            }
            gameLogs[0] = log;
        }
    }
    
    public String[] getGameLogs() {
        String[] result = new String[logCount];
        for (int i = 0; i < logCount; i++) {
            result[i] = gameLogs[i];
        }
        return result;
    }
    
    public boolean checkPassword(String password) {
        return this.password.equals(password);
    }
    
    public void addPuntos(int puntos) {
        this.puntos += puntos;
    }
    
    public String getUsername(){
        return username;
    }
    
    public String getPassword(){
        return password;
    }
    
    public int    getPuntos(){
        return puntos;
    }
    
    public void setUsername(String username) { this.username = username; }
    public void setPassword(String password) { this.password = password; }
    public void setPuntos(int puntos)        { this.puntos   = puntos;  }
    
    public String getId() { return getID(); }
    public int getPoints() { return puntos; }
    
    public static int  getTotalJugadores(){
        return playerCounter;
    }
    
    public static void resetCounter(){
        playerCounter = 0;
    }
    
    
    @Override
    public String toString() {
        return username + " (" + puntos + " puntos)";
    }
}