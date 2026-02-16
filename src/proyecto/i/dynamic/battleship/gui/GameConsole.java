package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;
import java.io.PrintStream;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class GameConsole extends JPanel {
    
    private GUI        mainGUI;
    private Battleship game;

    private static final Color CBG        = new Color(30, 34, 45);
    private static final Color CPANEL     = new Color(40, 44, 55);
    private static final Color CTEXT      = new Color(220, 220, 220);
    private static final Color CACC       = new Color(70, 130, 180);
    private static final Color CBTN       = new Color(60, 120, 170);
    private static final Color CONSOLE_BG = new Color(20, 23, 30);
    
    private JTextArea   consoleArea;
    private JTextField  inputField;
    private JButton     sendButton;
    private JButton     exitButton;
    
    private PrintStream      originalOut;
    private BlockingQueue<String> inputQueue;
    private Thread gameThread;
    
    public GameConsole(GUI mainGUI, Battleship game) {
        this.mainGUI = mainGUI;
        this.game    = game;
        this.inputQueue = new LinkedBlockingQueue<>();
        
        setLayout(new BorderLayout());
        setBackground(CBG);
        
        initComponents();
    }
    
    private void initComponents() {
        add(createHeader(),       BorderLayout.NORTH);
        add(createConsolePanel(), BorderLayout.CENTER);
        add(createInputPanel(),   BorderLayout.SOUTH);
    }
    
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(15, 30, 15, 30));
        
        JLabel titleLabel = new JLabel("BATTLESHIP - CONSOLA DE JUEGO");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setForeground(CACC);
        
        exitButton = new JButton("SALIR AL MENÚ");
        exitButton.setFont(new Font("Arial", Font.BOLD, 12));
        exitButton.setForeground(Color.WHITE);
        exitButton.setBackground(new Color(150, 60, 60));
        exitButton.setFocusPainted(false);
        exitButton.setBorderPainted(false);
        exitButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        exitButton.setPreferredSize(new Dimension(150, 35));
        exitButton.addActionListener(e -> handleExit());
        
        panel.add(titleLabel, BorderLayout.WEST);
        panel.add(exitButton,  BorderLayout.EAST);
        return panel;
    }
    
    private JPanel createConsolePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 10, 15));
        
        consoleArea = new JTextArea();
        consoleArea.setEditable(false);
        consoleArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        consoleArea.setBackground(CONSOLE_BG);
        consoleArea.setForeground(new Color(0, 255, 0));
        consoleArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(50, 50, 50), 2), BorderFactory.createEmptyBorder(10, 10, 10, 10)));
        
        JScrollPane scroll = new JScrollPane(consoleArea);
        scroll.setBorder(null);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        panel.add(scroll, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createInputPanel() {
        
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        
        JPanel inner = new JPanel(new BorderLayout(10, 0));
        inner.setBackground(CPANEL);
        inner.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        
        JLabel prompt = new JLabel(">");
        prompt.setFont(new Font("Consolas", Font.BOLD, 16));
        prompt.setForeground(CACC);
        
        inputField = new JTextField();
        inputField.setFont(new Font("Consolas", Font.PLAIN, 14));
        inputField.setBackground(CONSOLE_BG);
        inputField.setForeground(CTEXT);
        inputField.setCaretColor(CTEXT);
        inputField.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60, 64, 75), 1), BorderFactory.createEmptyBorder(8, 10, 8, 10)));
        
        sendButton = new JButton("ENVIAR");
        sendButton.setFont(new Font("Arial", Font.BOLD, 13));
        sendButton.setForeground(Color.WHITE);
        sendButton.setBackground(CBTN);
        sendButton.setFocusPainted(false);
        sendButton.setBorderPainted(false);
        sendButton.setCursor(new Cursor(Cursor.HAND_CURSOR));
        sendButton.setPreferredSize(new Dimension(100, 40));
        sendButton.addActionListener(e -> sendInput());
        
        inputField.addActionListener(e -> sendInput());
        
        inner.add(prompt,     BorderLayout.WEST);
        inner.add(inputField, BorderLayout.CENTER);
        inner.add(sendButton, BorderLayout.EAST);
        panel.add(inner, BorderLayout.CENTER);
        return panel;
    }
    
    public void startGame() {
        consoleArea.setText("");
        inputField.setText("");
        inputField.setEnabled(true);
        sendButton.setEnabled(true);
        inputQueue.clear();
        
        originalOut = System.out;
        GameConsoleOutputStream cos = new GameConsoleOutputStream(consoleArea);
        System.setOut(new PrintStream(cos, true));
        
        gameThread = new Thread(() -> {
            
            try {
                java.util.Scanner customScanner = new java.util.Scanner(new java.io.InputStream() {
                    private String currentLine = null;
                    private int position = 0;
                    
                    @Override
                    public int read() {
                        try {
                            while (currentLine == null || position >= currentLine.length()) {
                                currentLine = inputQueue.take() + "\n";
                                position = 0;
                            }
                            return currentLine.charAt(position++);
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                            return -1;
                        }
                    }
                });
                
                try {
                    java.lang.reflect.Field field = Battleship.class.getDeclaredField("sc");
                    field.setAccessible(true);
                    java.util.Scanner oldScanner = (java.util.Scanner) field.get(game);
                    field.set(game, customScanner);
                    
                    game.startGame();

                    field.set(game, oldScanner);
                    customScanner.close();
                
                } catch (Exception e) {
                    final String msg = e.getMessage();
                    SwingUtilities.invokeLater(() ->
                        consoleArea.append("\nError al configurar el juego: " + msg + "\n"));
                    e.printStackTrace();
                }
            } finally {
                SwingUtilities.invokeLater(() -> {
                    System.setOut(originalOut);
                    consoleArea.append("\n\n=== Juego terminado. Puedes regresar al menú. ===\n");
                    inputField.setEnabled(false);
                    sendButton.setEnabled(false);
                });
            }
        });
        
        gameThread.setDaemon(true);
        gameThread.start();
    }
    
    private void sendInput() {
        String input = inputField.getText();
        if (input.trim().isEmpty()) return;
        
        SwingUtilities.invokeLater(() -> {
            consoleArea.append("> " + input + "\n");
            consoleArea.setCaretPosition(consoleArea.getDocument().getLength());
        });
        
        inputQueue.offer(input);
        inputField.setText("");
        inputField.requestFocus();
    }
    
    private void handleExit() {
        int opt = JOptionPane.showConfirmDialog(
            this,
            "¿Deseas salir? La partida actual se perderá.",
            "Confirmar",
            JOptionPane.YES_NO_OPTION
        );
        
        if (opt == JOptionPane.YES_OPTION) {
            if (gameThread != null && gameThread.isAlive()) {
                gameThread.interrupt();
            }
            
            if (originalOut != null) {
                System.setOut(originalOut);
            }
            
            inputQueue.clear();
            mainGUI.showMainMenu();
        }
    }
}