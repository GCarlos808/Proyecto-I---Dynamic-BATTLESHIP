package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;

public class MainMenu extends JPanel {
    
    private GUI        mainGUI;
    private Battleship game;
    
    private static final Color CBG          = new Color(30, 34, 45);
    private static final Color CPANEL       = new Color(40, 44, 55);
    private static final Color CTEXT        = new Color(220, 220, 220);
    private static final Color CACC         = new Color(70, 130, 180);
    private static final Color CBTN         = new Color(60, 120, 170);
    private static final Color BUTTON_HOVER = new Color(80, 140, 190);
    
    private JLabel userInfoLabel;
    
    public MainMenu(GUI mainGUI, Battleship game) {
        this.mainGUI = mainGUI;
        this.game    = game;

        setLayout(new BorderLayout());
        setBackground(CBG);
        initComponents();
    }
    
    private void initComponents() {
        add(createTopPanel(),    BorderLayout.NORTH);
        add(createCenterPanel(), BorderLayout.CENTER);
    }
    
    private JPanel createTopPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel title = new JLabel("MENÚ PRINCIPAL");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(CACC);
        
        userInfoLabel = new JLabel();
        userInfoLabel.setFont(new Font("Arial", Font.PLAIN, 14));
        userInfoLabel.setForeground(CTEXT);
        updateUserInfo();
        
        panel.add(title,         BorderLayout.WEST);
        panel.add(userInfoLabel, BorderLayout.EAST);
        return panel;
    }
    
    private JPanel createCenterPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));
        
        JPanel btns = new JPanel();
        btns.setLayout(new BoxLayout(btns, BoxLayout.Y_AXIS));
        btns.setBackground(CBG);
        btns.setMaximumSize(new Dimension(500, 600));
        
        JButton play    = createMenuButton("JUGAR BATTLESHIP",  "Iniciar una nueva partida en la terminal");
        JButton config  = createMenuButton("CONFIGURACIÓN",     "Ajustar dificultad y modo de juego");
        JButton reports = createMenuButton("REPORTES",           "Ver historial y ranking");
        JButton profile = createMenuButton("MI PERFIL",          "Ver y modificar datos personales");
        JButton logout  = createMenuButton("CERRAR SESIÓN",      "Salir de la cuenta actual");
        
        play.addActionListener(e    -> handlePlayGame());
        config.addActionListener(e  -> mainGUI.showConfig());
        profile.addActionListener(e -> mainGUI.showProfile());
        logout.setBackground(new Color(150, 60, 60));
        logout.addActionListener(e  -> handleLogout());
        
        btns.add(play);    btns.add(Box.createRigidArea(new Dimension(0, 15)));
        btns.add(config);  btns.add(Box.createRigidArea(new Dimension(0, 15)));
        btns.add(reports); btns.add(Box.createRigidArea(new Dimension(0, 15)));
        btns.add(profile); btns.add(Box.createRigidArea(new Dimension(0, 15)));
        btns.add(logout);
        btns.setAlignmentX(Component.CENTER_ALIGNMENT);
        panel.add(btns);
        return panel;
    }
    
    private JButton createMenuButton(String title, String description) {
        JButton btn = new JButton();
        btn.setLayout(new BorderLayout());
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 80));
        btn.setPreferredSize(new Dimension(500, 80));
        btn.setBackground(CBTN);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        
        JPanel content = new JPanel();
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));
        content.setBackground(CBTN);
        content.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel lTitle = new JLabel(title);
        lTitle.setFont(new Font("Arial", Font.BOLD, 16));
        lTitle.setForeground(Color.WHITE);
        lTitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel lDesc = new JLabel(description);
        lDesc.setFont(new Font("Arial", Font.PLAIN, 12));
        lDesc.setForeground(new Color(200, 200, 200));
        lDesc.setAlignmentX(Component.LEFT_ALIGNMENT);
        content.add(lTitle);
        content.add(Box.createRigidArea(new Dimension(0, 5)));
        content.add(lDesc);
        
        btn.add(content, BorderLayout.CENTER);
        
        btn.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) {
                btn.setBackground(BUTTON_HOVER);
                content.setBackground(BUTTON_HOVER);
            }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) {
                btn.setBackground(CBTN);
                content.setBackground(CBTN);
            }
        });
        return btn;
    }
    
    private void handlePlayGame() {
        
        JOptionPane.showMessageDialog(this,
                "El juego se ejecutará en la terminal de Java.\n" +
                "Por favor, cambia a la ventana de la terminal para jugar.\n\n" +
                "Una vez terminado el juego, regresarás automáticamente al menú.",
                "Juego en Terminal",
                JOptionPane.INFORMATION_MESSAGE);
        
        Thread gameThread = new Thread(() -> {
            try {
                System.out.println("\n" + "=".repeat(70));
                System.out.println("BATTLESHIP DINÁMICO - INICIANDO PARTIDA");
                System.out.println("=".repeat(70));
                System.out.println("Usuario actual: " + game.getCurrentUser().getUsername());
                System.out.println("Dificultad: " + game.getCurrentDifficulty());
                System.out.println("Modo: " + game.getCurrentGameMode());
                System.out.println("=".repeat(70) + "\n");
                
                game.startGame();
                
                SwingUtilities.invokeLater(() -> {
                    updateUserInfo();
                    JOptionPane.showMessageDialog(MainMenu.this,
                            "¡Partida finalizada!\n" +
                            "Los resultados han sido guardados.",
                            "Juego Terminado",
                            JOptionPane.INFORMATION_MESSAGE);
                });
                
            } catch (Exception ex) {
                System.err.println("Error durante el juego: " + ex.getMessage());
                ex.printStackTrace();
                
                SwingUtilities.invokeLater(() -> {
                    JOptionPane.showMessageDialog(MainMenu.this,
                            "Ocurrió un error durante el juego.\n" +
                            "Revisa la terminal para más detalles.",
                            "Error",
                            JOptionPane.ERROR_MESSAGE);
                });
            }
        });
        
        gameThread.setDaemon(false);
        gameThread.start();
    }
    
    private void handleLogout() {
        int ok = JOptionPane.showConfirmDialog(this,
                "¿Cerrar sesión?", "Confirmar", JOptionPane.YES_NO_OPTION);
        if (ok == JOptionPane.YES_OPTION) {
            game.logout();
            mainGUI.showLogin();
        }
    }
    
    public void updateUserInfo() {
        if (game.getCurrentUser() != null) {
            userInfoLabel.setText(String.format("%s | Puntos: %d", 
                game.getCurrentUser().getUsername(), 
                game.getCurrentUser().getPuntos()));
        }
    }
}