package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;

public class Reports extends JPanel {

    private GUI        mainGUI;
    private Battleship game;
    
    private static final Color CBG    = new Color(30, 34, 45);
    private static final Color CPANEL = new Color(40, 44, 55);
    private static final Color CTEXT  = new Color(220, 220, 220);
    private static final Color CACC   = new Color(70, 130, 180);
    private static final Color CBTN   = new Color(60, 120, 170);
    
    private JTextArea displayArea;
    
    public Reports(GUI mainGUI, Battleship game) {
        this.mainGUI = mainGUI;
        this.game    = game;

        setLayout(new BorderLayout());
        setBackground(CBG);
        initComponents();
    }
    
    private void initComponents() {
        add(createHeader(),       BorderLayout.NORTH);
        add(createContentPanel(), BorderLayout.CENTER);
        add(createFooter(),       BorderLayout.SOUTH);
    }
    
    private JPanel createHeader() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        JLabel title = new JLabel("REPORTES");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(CACC);
        
        panel.add(title, BorderLayout.WEST);
        return panel;
    }
    
    private JPanel createContentPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        
        JPanel btns = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btns.setBackground(CBG);
        
        JButton lastBtn    = createButton("MIS ÚLTIMOS 10 JUEGOS");
        JButton rankingBtn = createButton("RANKING DE JUGADORES");
        lastBtn.addActionListener(e    -> showLastGames());
        rankingBtn.addActionListener(e -> showRanking());
        btns.add(lastBtn);
        btns.add(rankingBtn);
        
        displayArea = new JTextArea("Selecciona un reporte para visualizar");
        displayArea.setEditable(false);
        displayArea.setFont(new Font("Consolas", Font.PLAIN, 13));
        displayArea.setBackground(new Color(25, 28, 35));
        displayArea.setForeground(CTEXT);
        displayArea.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CACC, 1),BorderFactory.createEmptyBorder(15, 15, 15, 15)));
        
        JScrollPane scroll = new JScrollPane(displayArea);
        scroll.setBorder(null);
        
        JPanel scrollWrap = new JPanel(new BorderLayout());
        scrollWrap.setBackground(CBG);
        scrollWrap.add(Box.createRigidArea(new Dimension(0, 20)), BorderLayout.NORTH);
        scrollWrap.add(scroll, BorderLayout.CENTER);
        
        panel.add(btns,       BorderLayout.NORTH);
        panel.add(scrollWrap, BorderLayout.CENTER);
        return panel;
    }
    
    private JPanel createFooter() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(20, 0, 20, 0));
        
        JButton back = new JButton("REGRESAR AL MENÚ PRINCIPAL");
        back.setFont(new Font("Arial", Font.BOLD, 13));
        back.setForeground(Color.WHITE);
        back.setBackground(CBTN);
        back.setFocusPainted(false);
        back.setBorderPainted(false);
        back.setCursor(new Cursor(Cursor.HAND_CURSOR));
        back.setPreferredSize(new Dimension(300, 40));
        back.addActionListener(e -> mainGUI.showMainMenu());
        
        panel.add(back);
        return panel;
    }
    
    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(CBTN);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setPreferredSize(new Dimension(250, 40));
        return b;
    }
    
    private void showLastGames() {
        if (game.getCurrentUser() == null) {
            displayArea.setText("Error: No hay usuario logueado");
            return;
        }
        
        String[] logs = game.getLastGamesReport(game.getCurrentUser().getUsername());

        StringBuilder sb = new StringBuilder();
        sb.append("         MIS ÚLTIMOS 10 JUEGOS\n");
        sb.append(" ");
        
        if (logs.length == 0) {
            sb.append("Aún no has jugado ninguna partida.\n¡Empieza a jugar!");
        } else {
            for (int i = 0; i < logs.length; i++) {
                sb.append(String.format("%2d. %s\n\n", i + 1, logs[i]));
            }
        }
        
        displayArea.setText(sb.toString());
        displayArea.setCaretPosition(0);
    }
    
    private void showRanking() {
        
        String[] ranking = game.getPlayersRanking();

        StringBuilder sb = new StringBuilder();
        sb.append("         RANKING\n");
        
        if (ranking.length == 0) {
            sb.append("No hay jugadores registrados.");
        } else {
            for (String line : ranking) {
                sb.append(line).append("\n\n");
            }
        }
        
        displayArea.setText(sb.toString());
        displayArea.setCaretPosition(0);
    }
}
