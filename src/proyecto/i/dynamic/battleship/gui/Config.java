package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import proyecto.i.dynamic.battleship.Dificultad;
import proyecto.i.dynamic.battleship.Gamemode;
import javax.swing.*;
import java.awt.*;

public class Config extends JPanel {
    
    private GUI       mainGUI;
    private Battleship game;
    
    private static final Color CBG    = new Color(30, 34, 45);
    private static final Color CPANEL = new Color(40, 44, 55);
    private static final Color CTEXT  = new Color(220, 220, 220);
    private static final Color CACC   = new Color(70, 130, 180);
    private static final Color CBTN   = new Color(60, 120, 170);
    
    private ButtonGroup difficultyGroup;
    private ButtonGroup modeGroup;
    
    public Config(GUI mainGUI, Battleship game) {
        this.mainGUI = mainGUI;
        this.game    = game;
        
        setLayout(new BorderLayout());
        setBackground(CBG);
        
        initComponents();
    }
    
    private void initComponents() {
        add(createHeader(), BorderLayout.NORTH);
        add(createBody(),   BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
    }
    
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JLabel title = new JLabel("CONFIGURACIÓN"); 
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(CACC);
        
        panel.add(title, BorderLayout.WEST);
        return panel;
    }
    
    private JPanel createBody() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 50, 30, 50));
        
        JPanel dificultad = createDifSection();
        JPanel modePanel  = createGMSection();
        dificultad.setAlignmentX(Component.LEFT_ALIGNMENT);
        modePanel.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(dificultad);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(modePanel);
        return panel;
    }
    
    private JPanel createDifSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CACC, 1), BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JLabel title = new JLabel("DIFICULTAD");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(CACC);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel desc = new JLabel("Selecciona la cantidad de barcos por partida");
        desc.setFont(new Font("Arial", Font.PLAIN, 12));
        desc.setForeground(new Color(180, 180, 180));
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(desc);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        difficultyGroup = new ButtonGroup();
        
        JRadioButton easyRadio   = createRadioButton("Easy   - 5 barcos", Dificultad.EASY);
        JRadioButton normalRadio = createRadioButton("Normal - 4 barcos", Dificultad.NORMAL);
        JRadioButton expertRadio = createRadioButton("Expert - 2 barcos", Dificultad.EXPERT);
        JRadioButton geniusRadio = createRadioButton("Genius - 1 barco",  Dificultad.GENIUS);
        
        difficultyGroup.add(easyRadio);
        difficultyGroup.add(normalRadio);
        difficultyGroup.add(expertRadio);
        difficultyGroup.add(geniusRadio);
        
        selectDif(easyRadio, normalRadio, expertRadio, geniusRadio);
        
        panel.add(easyRadio);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(normalRadio);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(expertRadio);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(geniusRadio);
        return panel;
    }
    
    private JPanel createGMSection() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CACC, 1), BorderFactory.createEmptyBorder(20, 20, 20, 20)));
        
        JLabel title = new JLabel("MODO DE JUEGO");
        title.setFont(new Font("Arial", Font.BOLD, 18));
        title.setForeground(CACC);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        JLabel desc = new JLabel("Elige si quieres ver los barcos durante el juego");
        desc.setFont(new Font("Arial", Font.PLAIN, 12));
        desc.setForeground(new Color(180, 180, 180));
        desc.setAlignmentX(Component.LEFT_ALIGNMENT);
        
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(desc);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        
        modeGroup = new ButtonGroup();
        
        JRadioButton tutorialRadio = createRadioButton("Tutorial - Barcos visibles", Gamemode.TUTORIAL);
        JRadioButton arcadeRadio   = createRadioButton("Arcade   - Barcos ocultos",  Gamemode.ARCADE);

        modeGroup.add(tutorialRadio);
        modeGroup.add(arcadeRadio);
        
        if (game.getCurrentGameMode() == Gamemode.TUTORIAL) {
            tutorialRadio.setSelected(true);
        } else {
            arcadeRadio.setSelected(true);
        }
        
        panel.add(tutorialRadio);
        panel.add(Box.createRigidArea(new Dimension(0, 8)));
        panel.add(arcadeRadio);
        return panel;
    }
    
    private JRadioButton createRadioButton(String text, Object value) {
        JRadioButton radio = new JRadioButton(text);
        radio.setFont(new Font("Arial", Font.PLAIN, 14));
        radio.setForeground(CTEXT);
        radio.setBackground(CPANEL);
        radio.setFocusPainted(false);
        radio.setAlignmentX(Component.LEFT_ALIGNMENT);

        radio.addActionListener(e -> {
            if (value instanceof Dificultad) {
                game.setDificultad((Dificultad) value);
                showConfirmation("Dificultad: " + ((Dificultad) value).getDisplay());
            } else if (value instanceof Gamemode) {
                game.setGamemode((Gamemode) value);
                showConfirmation("Modo: " + ((Gamemode) value).getDisplay());
            }
        });
        return radio;
    }
    
    
    
    private void selectDif(JRadioButton easy, JRadioButton normal, JRadioButton expert, JRadioButton genius) {
        Dificultad actual = game.getCurrentDifficulty(); 
        switch (actual) {
            case EASY:   easy.setSelected(true);   break;
            case NORMAL: normal.setSelected(true); break;
            case EXPERT: expert.setSelected(true); break;
            case GENIUS: genius.setSelected(true); break;
        }
    }
    
    private JPanel createFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        JButton backBTN = new JButton("← REGRESAR AL MENÚ PRINCIPAL");
        backBTN.setFont(new Font("Arial", Font.BOLD, 13));
        backBTN.setForeground(Color.WHITE);
        backBTN.setBackground(CBTN);
        backBTN.setFocusPainted(false);
        backBTN.setBorderPainted(false);
        backBTN.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBTN.setPreferredSize(new Dimension(300, 40));
        backBTN.addActionListener(e -> mainGUI.showMainMenu());
        
        panel.add(backBTN);
        return panel;
    }
    
    private void showConfirmation(String message) {
        JOptionPane.showMessageDialog(this, message, "Configuración Actualizada",
                JOptionPane.INFORMATION_MESSAGE);
    }
}