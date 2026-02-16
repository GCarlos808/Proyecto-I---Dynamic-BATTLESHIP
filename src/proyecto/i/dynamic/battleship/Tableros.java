package proyecto.i.dynamic.battleship;

import java.util.ArrayList;
import java.util.Random;

public class Tableros {

    private String tableroA[][] = new String [8][8];
    private String tableroB[][] = new String [8][8];
    
    private int hitsPA = 0;
    private int hitsAZ = 0;
    private int hitsSM = 0;
    private int hitsDT = 0;
    
    boolean[][] celdaProhibida = new boolean[8][8];

    private ArrayList<Barco> flota = new ArrayList<>();
    private ArrayList<Coordenadas> posicionesFlota = new ArrayList<>();
    
    private Random random = new Random();
    
    public Tableros(){
        initTablero(tableroA);
        initTablero(tableroB);
    }
    
    public void initTablero(String [][] tablero){
        tablero[0][0] = " ";
        
        for (int i = 0; i < tablero.length; i++){
            tablero[i][0] = Integer.toString(i);
               
        }
        
        for (int j = 0; j < tablero.length; j++){
            tablero[0][j] = Integer.toString(j);
        }
        
        for (int i = 1; i < tablero.length; i++){
            for (int j = 1; j < tablero[0].length; j++){
                tablero[i][j] = "~";
            }
        }
    }
    
    public void desplegarFlota(Coordenadas coord, Barco b) {
        colocarEnTablero(coord, b);
        flota.add(b);
        posicionesFlota.add(coord);
    }
    
    public void colocarEnTablero(Coordenadas coord, Barco b) {
        int x  = coord.getX() + 1;
        int y  = coord.getY() + 1;
        int dx = 0, dy = 0;
        
        switch (Character.toUpperCase(b.getDireccion())) {
            case 'N': dy = -1; break;
            case 'S': dy =  1; break;
            case 'E': dx =  1; break;
            case 'O': dx = -1; break;
        }

        for (int i = 0; i < b.getTamaño(); i++) {
            tableroA[y + i * dy][x + i * dx] = b.getCodigo();
        }
    }
    
    private ArrayList<String> getInfoCeldas(Coordenadas coord, Barco b){
        ArrayList<String> celdas = new ArrayList<>();
        
        int x = coord.getX() +1;
        int y = coord.getY() +1;
        int dx = 0;
        int dy = 0;
        
        
        switch (Character.toUpperCase(b.getDireccion())){
            case 'N': dy = -1; break;
            case 'S': dy =  1; break;
            case 'E': dx =  1; break;
            case 'O': dx = -1; break;
        }
        
        for (int i = 0; i < b.getTamaño(); i++) {
            celdas.add((y+i*dy) + "," + (x+i*dx));
        }
        return celdas;
    }
    
    public boolean isValidLocation(Coordenadas coord, Barco b){
        int xCoordenadas = coord.getX() +1;
        int yCoordenadas = coord.getY()+ 1;
        
        int tamaño = b.getTamaño();
        char direccion = Character.toUpperCase(b.getDireccion());
        
        int dx = 0;
        int dy = 0;
        
        switch (direccion){
            case 'N': dy = -1; break;
            case 'S': dy =  1; break;
            case 'E': dx =  1; break;
            case 'O': dx = -1; break;
            
            default:    return false;
        }
        
        for (int i = 0; i < tamaño; i++) {
            int filaActual = yCoordenadas + (i*dy);
            int colActual  = xCoordenadas + (i*dx);
            
            if (filaActual < 1 || filaActual >= tableroA.length || colActual <1 || colActual >= tableroA[0].length) {
                return false;
            }
            
            if (!tableroA[filaActual][colActual].equals("~")){
                return false;
                
            }
        }
        return true;
    }
    
    public boolean isValidAttack(Coordenadas coord) {
        int yCoordenadas = coord.getY() +1;
        int xCoordenadas = coord.getX() +1;
        
        if(xCoordenadas < 1 || xCoordenadas >= tableroA[0].length){
            return false;
        }
        
        if(yCoordenadas < 1 || yCoordenadas >= tableroA.length){
            return false;
        }
        return true;
    }
    
    public String hitMiss (Coordenadas coord, Tableros oponente){
        int y = coord.getY() +1;
        int x = coord.getX() +1;
        String celda = oponente.getTableroA()[y][x];
        
        
        switch (celda) {
            case "PA":
                oponente.hitsPA++;
                if (oponente.hitsPA == 5) {
                    System.out.println("¡Se hundió el PortaAviones enemigo!");
                    oponente.eliminarBarco("PA");
                }
                break;
                
            case "AZ":
                oponente.hitsAZ++;
                if (oponente.hitsAZ == 4) {
                    System.out.println("¡Se hundió el Acorazado enemigo!");
                    oponente.eliminarBarco("AZ");
                }
                break;
                
            case "SM":
                oponente.hitsSM++;
                if (oponente.hitsSM == 3) {
                    System.out.println("¡Se hundió el Submarino enemigo!");
                    oponente.eliminarBarco("SM");
                }
                break;
                
            case "DT":
                oponente.hitsDT++;
                if (oponente.hitsDT == 2) {
                    System.out.println("¡Se hundió el Destructor enemigo!");
                    oponente.eliminarBarco("DT");
                }
                break;   
        }
        
        if (!celda.equals("~")) {
            oponente.tableroA[y][x] = "X";
            this.tableroB[y][x]     = "H";
            
            if(!oponente.isDefeated()){
                oponente.reorganizarFlota();
            }
            return "H";
        }
        
        this.tableroB[y][x] = "M";
        return "M";
    }
    
    public void reorganizarFlota(){
        ArrayList<String> celdasProhibidas = new ArrayList<>();
        
        for (int i = 1; i < flota.size(); i++){
            celdasProhibidas.addAll(getInfoCeldas(posicionesFlota.get(i), flota.get(i)));
            
        }
        
        for (int i = 1; i < tableroA.length; i++) {
            for (int j = 1; j < tableroA[0].length; j++) {
                if (tableroA[i][j].equals("X")){
                   celdasProhibidas.add(i + "," +j);    
                }
            }
        }
        
        for (int i = 1; i < tableroA.length; i++){
            for ( int j = 1; j < tableroA[0].length; j++){
                
                String celda = tableroA[i][j];
                
                if (!celda.equals("~") && !celda.equals("X")){
                   tableroA[i][j] = "~";    
                }
            }
        }
        
        posicionesFlota.clear();
        
        for (Barco b : flota) {
            Coordenadas nuevaPos = colocarBarcoAleatorio(b, celdasProhibidas);
            posicionesFlota.add(nuevaPos);
            
        }
        
        System.out.println("La Flota enemiga ha reposicionado sus Barcos");
    }
    
    private Coordenadas colocarBarcoAleatorio(Barco b, ArrayList<String> celdasProhibidas){
        
        int x = random.nextInt(7);
        int y = random.nextInt(7);
        
        char[] direcciones = { 'N', 'S', 'E', 'O'};
        b.setDireccion(direcciones[random.nextInt(4)]);
        
        Coordenadas coord = new Coordenadas(x, y);
        
        ArrayList<String> celdasBarco = getInfoCeldas(coord, b);
        
        boolean hayConflicto = false;
        
        for(String celda : celdasBarco){
            if(celdasProhibidas.contains(celda)) {
                hayConflicto = true;
                break;
            }
        }
        
        if (isValidLocation(coord, b) && !hayConflicto){
            colocarEnTablero(coord, b);
            
            return coord;
        }
        
        return colocarBarcoAleatorio(b, celdasProhibidas);
    }
    
    public void clearMisses() {
        for (int i = 1; i < tableroB.length; i++) {
            for (int j = 1; j < tableroB[0].length; j++) {
                if (tableroB[i][j].equals("M")) {
                    tableroB[i][j] = "~";
                }
            }
        }
    }
    
    public boolean wasHit(int row, int col) {
        int r = row + 1;
        int c = col + 1;
        if (r < 1 || r >= tableroA.length || c < 1 || c >= tableroA[0].length) return false;
        return tableroA[r][c].equals("X");
    }
    
    public boolean flotaHundida() {
        return flota.isEmpty();
    }
    
    public boolean GameOver() {
        return flotaHundida();
    }
    
    public int countBarcosVivos() {
        return flota.size();
    }
    
    public void display(boolean mostrarBarcos) {
        System.out.println("   0    1    2    3    4    5    6    7");
        for (int i = 1; i < tableroA.length; i++) {
            System.out.print((i - 1) + "  ");
            for (int j = 1; j < tableroA[0].length; j++) {
                String c = tableroA[i][j];
                
                if (!mostrarBarcos && !c.equals("~") && !c.equals("X")) {
                    System.out.printf("%-5s", "~");
                } else {
                    System.out.printf("%-5s", c);
                }
            }
            System.out.println();
        }
    }
    
    public boolean isDefeated() {
        return flota.isEmpty();
    }
    
    public void eliminarBarco(String codigo) {
        for (int i = 0; i < flota.size(); i++) {
            if (flota.get(i).getCodigo().equals(codigo)) {
                flota.remove(i);
                posicionesFlota.remove(i);
                return;
            }
        }
    }
    
    public void printResult(String result){
        if(result.equals("H")){
            System.out.println("¡Excelente Golpe Soldado!");
        } else {
            System.out.println("¡Fallaste ese tiro Soldado!");
        }
    }
    
    
    public void printTableroA(){
        System.out.println("TABLERO PROPIO");
            for (int i= 0; i<tableroA.length; i++) {
                for (int j = 0; j < tableroA[0].length;j++) {
                    System.out.printf("%-4s", tableroA[i][j]);
                }
                System.out.println();
            }
    }
    
    public void printTableroB(){
        System.out.println("TABLERO ENEMIGO");
            for (int i= 0; i<tableroB.length; i++) {
                for (int j = 0; j < tableroB[0].length;j++) {
                    System.out.printf("%-4s", tableroB[i][j]);
                }
                System.out.println();
            }
    }
    
    public String [][] getTableroA() {
        return tableroA;
    }
    
    public String [][] getTableroB() {
        return tableroB;
    }
    
}