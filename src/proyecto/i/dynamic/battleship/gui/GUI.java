package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;

public class GUI extends JFrame {
    
    private Battleship  game;
    private CardLayout  cardLayout;
    private JPanel      mainPanel;
    
    private Login       loginPanel;
    private MainMenu    mainMenuPanel;
    private Config      configPanel;
    private Reports     reportsPanel;
    private Profile     profilePanel;
    
    private static final String LOGIN        = "LOGIN";
    private static final String MAIN_MENU    = "MAIN_MENU";
    private static final String CONFIG       = "CONFIG";
    private static final String REPORTS      = "REPORTS";
    private static final String PROFILE      = "PROFILE";
    
    public GUI() {
        game = new Battleship();
        
        setTitle("Battleship Dinámico");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 700);
        setLocationRelativeTo(null);
        setResizable(false);
        
        initComponents();
        setVisible(true);
        
        System.out.println("=".repeat(70));
        System.out.println("BATTLESHIP DINÁMICO - SISTEMA INICIADO");
        System.out.println("=".repeat(70));
        System.out.println("Interfaz gráfica cargada correctamente");
        System.out.println("Las partidas se jugarán en esta terminal");
        System.out.println("=".repeat(70) + "\n");
    }
    
    private void initComponents() {
        cardLayout       = new CardLayout();
        mainPanel        = new JPanel(cardLayout);
        
        loginPanel       = new Login(this, game);
        mainMenuPanel    = new MainMenu(this, game);
        configPanel      = new Config(this, game);
        reportsPanel     = new Reports(this, game);
        profilePanel     = new Profile(this, game);
        
        mainPanel.add(loginPanel,       LOGIN);
        mainPanel.add(mainMenuPanel,    MAIN_MENU);
        mainPanel.add(configPanel,      CONFIG);
        mainPanel.add(reportsPanel,     REPORTS);
        mainPanel.add(profilePanel,     PROFILE);
        
        add(mainPanel);
        showLogin();
    }
    
    public void showLogin() {
        loginPanel.resetPanel();
        cardLayout.show(mainPanel, LOGIN);
    }
    
    public void showMainMenu() {
        mainMenuPanel.updateUserInfo();
        cardLayout.show(mainPanel, MAIN_MENU);
    }
    
    public void showConfig() {
        cardLayout.show(mainPanel, CONFIG);
    }
    
    
    public void showProfile() {
        profilePanel.updateUserInfo();
        cardLayout.show(mainPanel, PROFILE);
    }
}
