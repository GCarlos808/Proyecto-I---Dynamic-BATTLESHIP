package proyecto.i.dynamic.battleship;

import java.util.Scanner;
import java.util.ArrayList;

public class Battleship implements Playable, Reportable{

    private ArrayList<Player> players;
    private Player currentUser;
    
    private Player player1;
    private Player player2;
    
    private Tableros tablero1;
    private Tableros tablero2;
    
    private Dificultad currentDif;
    private Gamemode     gamemode;
    
    private boolean playerTurn;
    protected Scanner sc;
    private ArrayList<Gamelog> gamelogs;
    
    public Battleship() {

        this.players = new ArrayList<>();
        this.currentDif = Dificultad.NORMAL;
        this.gamemode = Gamemode.TUTORIAL;
        this.sc= new Scanner(System.in);
        this.gamelogs = new ArrayList<>();
        this.currentUser = null;
        
    }
    
    public boolean login(String username, String password){
        
        try {
            for (Player player : players) {
                if(player.getUsername().equals(username)){
                    if (player.checkPassword(password)){
                        currentUser = player;
                        return true;
                    } else {
                        throw new Exception("Contraseña incorrecta");
                    }
                }
            }
            throw new Exception ("Usuario no encontrado");
        } catch (Exception e){
            System.out.println("Error de login: " +e.getMessage());
            return false;
        }
    }
    
    public boolean createPlayer(String username, String password){
        
        try {
            if (usernameExistente(username)) {
                throw new Exception("Ese username ya existe");
            }
            if (username == null || username.trim().isEmpty() || password == null || password.trim().isEmpty()){
                throw new Exception("Los campos de Username y Password están vacíos");
            }
            
            Player newPlayer = new Player(username, password);
            players.add(newPlayer);
            currentUser = newPlayer;
            return true;
        } catch (Exception e) {
            System.out.println("Error al crear un nuevo Jugador: " + e.getMessage());
            return false;
        }
        
    }
    
    private boolean usernameExistente(String username) {
        for (Player p : players) {
            if (p.getUsername().equalsIgnoreCase(username)) return true;
        }
        return false;
    }
    
    public Player playerFinder(String name){
        for (Player player :players) {
            if (player.getUsername().equalsIgnoreCase(name)) {
                return player;   
            }
        }
        return null;
    }
    
    public void logout(){
        currentUser = null;
    }
    
    public boolean switchUser (String newUsername, String newPassword){
        
        try {
            if (currentUser == null) {
                throw new Exception("No hay usuario ingresado");
            } if(newUsername != null && !newUsername.trim().isEmpty()){
                for(Player player : players){
                    if (player.getUsername().equalsIgnoreCase(newUsername) && !player.equals(currentUser)){
                        throw new Exception("Ese username ya existe");
                    }
                }
                currentUser.setUsername(newUsername);
            }
            if (newPassword != null && !newPassword.trim().isEmpty()) {
                currentUser.setPassword(newPassword);
            }
            return true;
        } catch (Exception e){
            System.out.println("El usuario no pudo ser modificado: " + e.getMessage());
            return false;
        }  
    }
    
    public boolean deleteUser() {
        if (currentUser == null) return false;
        players.remove(currentUser);
        currentUser = null;
        return true;
    }
    
    
    //  - - - - - - - - - - - - - - - - - - 
    
    public void setDificultad(Dificultad dif){
        this.currentDif = dif;
    }
    
    public void setGamemode(Gamemode mode){
        this.gamemode   = mode;
    }

    @Override
    public void empezarJuego() {
        startGame();
    }

    @Override
    public void terminarJuego() {
        endGame(null, null, false);
    }

    @Override
    public boolean jugarTurno(int row, int col) {
        return playTurn(row, col);
    }

    @Override
    public boolean isGameOver() {
        if (tablero1 == null || tablero2 == null) return true;
        return tablero1.GameOver() || tablero2.GameOver();
    }
    
    
    @Override
    public String[] getLastReport(String playerUsername) {
        return getLastGamesReport(playerUsername);
    }

    @Override
    public String[] getRanking() {
        return getPlayersRanking();
    }
    
    public String[] getLastGamesReport(String playerUsername) {
        Player p = playerFinder(playerUsername);
        return (p == null) ? new String[0] : p.getGameLogs();
    }
    
    public String[] getPlayersRanking() {
        
        ArrayList<Player> sorted = new ArrayList<>(players);
        
        for (int i = 0; i < sorted.size() - 1; i++) {
            for (int j = 0; j < sorted.size() - i - 1; j++) {
                if (sorted.get(j).getPuntos() < sorted.get(j + 1).getPuntos()) {
                    Player tmp = sorted.get(j);
                    sorted.set(j, sorted.get(j + 1));
                    sorted.set(j + 1, tmp);
                }
            }
        }
        
        String[] ranking = new String[sorted.size()];
        for (int i = 0; i < sorted.size(); i++) {
            ranking[i] = (i + 1) + ". " + sorted.get(i).getInfo();
        }
        return ranking;
    }
    
    public void startGame() {
        try {
            if (currentUser == null) {
                System.out.println("Debes estar ingresado para iniciar el juego.");
                return;
            }

            System.out.println("Ingresa el usuario del Jugador #2 ('EXIT' para cancelar):");
            String p2Name = sc.nextLine().trim();

            if (p2Name.equalsIgnoreCase("EXIT")) {
                System.out.println("Partida cancelada.");
                return;
            }

            Player p2 = playerFinder(p2Name);

            while (p2 == null || p2.equals(currentUser)) {
                System.out.println(p2 == null ? "Jugador no encontrado." : "No puedes jugar contra ti mismo.");
                System.out.println("Ingresa el usuario del Jugador #2 ('EXIT' para cancelar):");
                p2Name = sc.nextLine().trim();
                if (p2Name.equalsIgnoreCase("EXIT")) { 
                    System.out.println("Partida cancelada."); 
                    return; 
                }
                p2 = playerFinder(p2Name);
            }
            
            player1    = currentUser;
            player2    = p2;
            tablero1   = new Tableros();
            tablero2   = new Tableros();
            playerTurn = true;
            
            System.out.println("\n=== INICIANDO PARTIDA ===");
            System.out.println("Jugador 1: " + player1.getUsername());
            System.out.println("Jugador 2: " + player2.getUsername());
            System.out.println("Dificultad: " + currentDif);
            System.out.println("Modo: " + gamemode);
            
            System.out.println("\n--- Configuración de tableros ---");
            System.out.println("Presiona ENTER para que " + player1.getUsername() + " coloque sus barcos...");
            sc.nextLine();
            clearScreen();

            desplegarFlotaInteractiva(player1, tablero1);
            
            System.out.println("\n--- Cambio de jugador ---");
            System.out.println("Presiona ENTER cuando " + player2.getUsername() + " esté listo...");
            sc.nextLine();
            clearScreen();

            desplegarFlotaInteractiva(player2, tablero2);
            
            System.out.println("\n¡Todos los barcos colocados! Presiona ENTER para comenzar...");
            sc.nextLine();
            clearScreen();

            play();

        } catch (Exception e) {
            System.out.println("Error al iniciar el juego: " + e.getMessage());
            e.printStackTrace();
        }
    }
    
    private void desplegarFlotaInteractiva(Player jugador, Tableros tablero) {
        
        int barcosMax = currentDif.getBarcosPermitidos();
        
        System.out.println("\n=== " + jugador.getUsername() + ": Coloca tus " + barcosMax + " barcos ===");

        for (int i = 0; i < barcosMax; i++) {
            
            System.out.println("\n--- Barco " + (i + 1) + " de " + barcosMax + " ---");
            tablero.printTableroA();
            
            TiposBarcos tipo = null;
            
            while (tipo == null) {
                System.out.print("Código del barco (PA/AZ/SM/DT): ");
                String entrada = sc.nextLine().trim().toUpperCase();
                if (entrada.isEmpty()) continue;
                
                tipo = TiposBarcos.porCodigo(entrada);
                if (tipo == null) System.out.println("Código inválido. Usa PA, AZ, SM o DT.");
            }
            
            Barco barco = new Barco(tipo);

            int fila = -1;
            while (fila < 0 || fila > 6) {
                try {
                    System.out.print("Fila inicial (0-6): ");
                    String input = sc.nextLine().trim();
                    if (input.isEmpty()) continue;
                    fila = Integer.parseInt(input);
                    if (fila < 0 || fila > 6) {
                        System.out.println("Debe ser entre 0 y 6");
                        fila = -1;
                    }
                } catch (NumberFormatException ex) { 
                    System.out.println("Ingresa un número válido");
                    fila = -1; 
                }
            }
            
            int col = -1;
            while (col < 0 || col > 6) {
                try {
                    System.out.print("Columna inicial (0-6): ");
                    String input = sc.nextLine().trim();
                    if (input.isEmpty()) continue;
                    col = Integer.parseInt(input);
                    if (col < 0 || col > 6) {
                        System.out.println("Debe ser entre 0 y 6");
                        col = -1;
                    }
                } catch (NumberFormatException ex) { 
                    System.out.println("Ingresa un número válido");
                    col = -1; 
                }
            }
            
            char dir = ' ';
            while (dir != 'N' && dir != 'S' && dir != 'E' && dir != 'O') {
                System.out.print("Dirección (N/S/E/O): ");
                String d = sc.nextLine().trim().toUpperCase();
                if (d.isEmpty()) continue;
                dir = d.charAt(0);
                if (dir != 'N' && dir != 'S' && dir != 'E' && dir != 'O') {
                    System.out.println("Debe ser N, S, E u O");
                }
            }
            barco.setDireccion(dir);
            
            Coordenadas coord = new Coordenadas(col, fila);
            if (tablero.isValidLocation(coord, barco)) {
                tablero.desplegarFlota(coord, barco);
                System.out.println("✓ Barco colocado exitosamente!");
            } else {
                System.out.println("✗ Posición inválida. Intenta de nuevo.");
                i--;
            }
        }
        
        System.out.println("\n¡Tablero completo!");
        tablero.printTableroA();
    }
    
    private void play() {
        boolean gameActive = true;

        while (gameActive) {
            
            Player   currentPlayer  = playerTurn ? player1   : player2;
            Player   rival          = playerTurn ? player2   : player1;
            Tableros tableroRival   = playerTurn ? tablero2  : tablero1;

            System.out.println("\n" + "~".repeat(60));
            System.out.println(">>> TURNO DE: " + currentPlayer.getUsername() + " <<<");
            System.out.println(rival.getUsername() + " tiene " + tableroRival.countBarcosVivos() + " barco(s) restante(s)");
            System.out.println("~".repeat(60));
            
            System.out.println("\nTablero de " + rival.getUsername() + ":");
            tableroRival.display(gamemode.getVisibilidad());

            int row = -99;
            while (row == -99) {
                try {
                    System.out.print("\nFila de ataque (0-6, o -1 para retirarse): ");
                    String input = sc.nextLine().trim();
                    if (input.isEmpty()) continue;
                    row = Integer.parseInt(input);
                } catch (NumberFormatException ex) { 
                    System.out.println("Ingresa un número válido");
                    row = -99; 
                }
            }
            
            if (row == -1) {
                System.out.print("¿Confirmas retiro? (S/N): ");
                String confirm = sc.nextLine().trim().toUpperCase();
                if (confirm.equals("S") || confirm.equals("SI") || confirm.equals("SÍ")) {
                    endGame(rival, currentPlayer, true);
                    return;
                } else {
                    System.out.println("Retiro cancelado. Continúa tu turno.");
                    continue;
                }
            }
            
            int col = -99;
            while (col == -99) {
                try {
                    System.out.print("Columna de ataque (0-6, o -1 para retirarse): ");
                    String input = sc.nextLine().trim();
                    if (input.isEmpty()) continue;
                    col = Integer.parseInt(input);
                } catch (NumberFormatException ex) { 
                    System.out.println("Ingresa un número válido");
                    col = -99; 
                }
            }
            
            if (col == -1) {
                System.out.print("¿Confirmas retiro? (S/N): ");
                String confirm = sc.nextLine().trim().toUpperCase();
                if (confirm.equals("S") || confirm.equals("SI") || confirm.equals("SÍ")) {
                    endGame(rival, currentPlayer, true);
                    return;
                } else {
                    System.out.println("Retiro cancelado. Continúa tu turno.");
                    continue;
                }
            }
            
            gameActive = playTurn(row, col);
            
            if (!gameActive) {
                endGame(currentPlayer, rival, false);
            } else {
                tableroRival.clearMisses();
                playerTurn = !playerTurn;
                System.out.println("\n[Presiona ENTER para continuar...]");
                sc.nextLine();
                clearScreen();
            }
        }
    }
    
    private boolean playTurn(int row, int col) {
        
        Tableros tableroRival = playerTurn ? tablero2 : tablero1;
        Tableros tableroActual = playerTurn ? tablero1 : tablero2;

        Coordenadas coord = new Coordenadas(col, row);

        if (!tableroRival.isValidAttack(coord)) {
            System.out.println("✗ Coordenada fuera del tablero. Turno perdido.");
            return true;
        }
        
        String result = tableroActual.hitMiss(coord, tableroRival);
        tableroActual.printResult(result);
        
        if (result.equals("H")) {
            System.out.println("⚠ ¡TABLERO REGENERADO! Los barcos del rival se han reposicionado.");
        }
        
        return !tableroRival.flotaHundida();
    }
    
    private void endGame(Player winner, Player loser, boolean fueRetiro) {
        if (winner == null || loser == null) return;

        System.out.println("\n" + "=".repeat(60));
        System.out.println("🏆 ¡JUEGO TERMINADO! 🏆");
        System.out.println("Ganador: " + winner.getUsername());
        System.out.println("Perdedor: " + loser.getUsername());
        if (fueRetiro) {
            System.out.println("Motivo: " + loser.getUsername() + " se retiró");
        } else {
            System.out.println("Motivo: Todos los barcos de " + loser.getUsername() + " fueron hundidos");
        }
        System.out.println("=".repeat(60));
        
        winner.addPuntos(3);
        
        Gamelog log = new Gamelog(winner.getUsername(), loser.getUsername(), currentDif, fueRetiro);
        gamelogs.add(log);

        winner.addGameLog(log.getDescripcion());
        loser.addGameLog(log.getDescripcion());
        
        System.out.println("\n" + winner.getUsername() + " ganó +3 puntos");
        System.out.println("Puntos totales de " + winner.getUsername() + ": " + winner.getPuntos());
    }
    
    private void clearScreen() {
        for (int i = 0; i < 50; i++) System.out.println();
    }
    
    public Player getCurrentUser() {
        return currentUser;
    }
    
    public Dificultad getCurrentDifficulty() {
        return currentDif;
    }
    
    public Gamemode getCurrentGameMode() {
        return gamemode;
    }
    
    public ArrayList<Player> getPlayers() {
        return players;
    }
}