package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;

public class Profile extends JPanel {
    
    private GUI        mainGUI;
    private Battleship game;
    
    private static final Color CBG    = new Color(30, 34, 45);
    private static final Color CPANEL = new Color(40, 44, 55);
    private static final Color CTEXT  = new Color(220, 220, 220);
    private static final Color CACC   = new Color(70, 130, 180);
    private static final Color CBTN   = new Color(60, 120, 170);
    
    private JLabel userInfoLabel;
    
    public Profile(GUI mainGUI, Battleship game) {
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
        
        JLabel title = new JLabel("👤 MI PERFIL");
        title.setFont(new Font("Arial", Font.BOLD, 28));
        title.setForeground(CACC);
        
        panel.add(title, BorderLayout.WEST);
        return panel;
    }
    
    private JPanel createContentPanel() {
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CBG);
        panel.setBorder(BorderFactory.createEmptyBorder(40, 0, 40, 0));
        
        JPanel info    = createUserInfoPanel();
        JPanel actions = createActionsPanel();
        info.setAlignmentX(Component.CENTER_ALIGNMENT);
        actions.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        panel.add(info);
        panel.add(Box.createRigidArea(new Dimension(0, 30)));
        panel.add(actions);
        return panel;
    }
    
    private JPanel createUserInfoPanel() {
        
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(CACC, 1), BorderFactory.createEmptyBorder(30, 40, 30, 40)));
        panel.setMaximumSize(new Dimension(600, 200));
        
        JLabel title = new JLabel("INFORMACIÓN DE LA CUENTA");
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(CACC);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);
        
        userInfoLabel = new JLabel();
        userInfoLabel.setFont(new Font("Consolas", Font.PLAIN, 14));
        userInfoLabel.setForeground(CTEXT);
        userInfoLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        updateUserInfo();
        
        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(userInfoLabel);
        return panel;
    }
    
    private JPanel createActionsPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CBG);
        panel.setMaximumSize(new Dimension(500, 300));
        
        JButton viewBtn   = createActionButton("VER MIS DATOS COMPLETOS");
        JButton modifyBtn = createActionButton("MODIFICAR MIS DATOS");
        JButton deleteBtn = createActionButton("ELIMINAR MI CUENTA");
        
        viewBtn.addActionListener(e   -> showUserData());
        modifyBtn.addActionListener(e -> showModifyDialog());
        deleteBtn.setBackground(new Color(180, 60, 60));
        deleteBtn.addActionListener(e -> handleDeleteAccount());
        
        panel.add(viewBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(modifyBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(deleteBtn);
        return panel;
    }
    
    private JButton createActionButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        b.setFont(new Font("Arial", Font.BOLD, 14));
        b.setForeground(Color.WHITE);
        b.setBackground(CBTN);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        return b;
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
    
    private void showUserData() {
        if (game.getCurrentUser() == null) return;
        
        JTextArea ta = new JTextArea(game.getCurrentUser().getInfo());
        ta.setEditable(false);
        ta.setFont(new Font("Consolas", Font.PLAIN, 13));
        ta.setBackground(new Color(25, 28, 35));
        ta.setForeground(CTEXT);
        ta.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JOptionPane.showMessageDialog(this, ta, "Datos Completos", JOptionPane.INFORMATION_MESSAGE);
    }
    
    private void showModifyDialog() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        JLabel hint      = new JLabel("Deja en blanco lo que no deseas cambiar");
        hint.setAlignmentX(Component.LEFT_ALIGNMENT);
        JLabel uLbl      = new JLabel("Nuevo Username:");
        JTextField uFld  = new JTextField(20);
        uFld.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        JLabel pLbl          = new JLabel("Nueva Contraseña:");
        JPasswordField pFld  = new JPasswordField(20);
        pFld.setMaximumSize(new Dimension(Integer.MAX_VALUE, 25));
        
        panel.add(hint);
        panel.add(Box.createRigidArea(new Dimension(0, 15)));
        panel.add(uLbl); panel.add(uFld);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(pLbl); panel.add(pFld);
        
        int res = JOptionPane.showConfirmDialog(this, panel, "Modificar Datos", JOptionPane.OK_CANCEL_OPTION, JOptionPane.PLAIN_MESSAGE);
        
        if (res == JOptionPane.OK_OPTION) {
            String nu = uFld.getText().trim();
            String np = new String(pFld.getPassword()).trim();
            
            if (nu.isEmpty() && np.isEmpty()) {
                JOptionPane.showMessageDialog(this, "No se realizaron cambios",
                        "Información", JOptionPane.INFORMATION_MESSAGE);
                return;
            }
            if (game.switchUser(nu.isEmpty() ? null : nu, np.isEmpty() ? null : np)) {
                updateUserInfo();
                JOptionPane.showMessageDialog(this, "¡Datos modificados!",
                        "Éxito", JOptionPane.INFORMATION_MESSAGE);
            } else {
                JOptionPane.showMessageDialog(this, "No se pudieron modificar los datos",
                        "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleDeleteAccount() {
        int ok = JOptionPane.showConfirmDialog(this,
                "¿Eliminar cuenta permanentemente?", "Confirmar",
                JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);

        if (ok == JOptionPane.YES_OPTION) {
            if (game.deleteUser()) {
                JOptionPane.showMessageDialog(this, "Cuenta eliminada.",
                        "Cuenta Eliminada", JOptionPane.INFORMATION_MESSAGE);
                mainGUI.showLogin();
            }
        }
    }
    
    public void updateUserInfo() {
        if (game.getCurrentUser() != null) {
            String info = String.format("<html><div style='text-align:center;'>" + "<p><b>Usuario:</b> %s</p>" + "<p><b>Puntos:</b> %d</p>" + "<p><b>ID:</b> %s</p>" + "<p><b>Creado:</b> %s</p>" +"</div></html>", game.getCurrentUser().getUsername(),
                game.getCurrentUser().getPoints(),
                game.getCurrentUser().getId(),
                game.getCurrentUser().getFormattedDate()
            );
            userInfoLabel.setText(info);
        }
    }
}