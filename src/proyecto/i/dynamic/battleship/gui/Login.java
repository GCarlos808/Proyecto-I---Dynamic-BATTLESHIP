package proyecto.i.dynamic.battleship.gui;

import proyecto.i.dynamic.battleship.Battleship;
import javax.swing.*;
import java.awt.*;

public class Login extends JPanel {
    
    private GUI        mainGUI;
    private Battleship game;
    
    private static final Color CBG          = new Color(30, 34, 45);
    private static final Color CPANEL       = new Color(40, 44, 55);
    private static final Color CTEXT        = new Color(220, 220, 220);
    private static final Color CACC         = new Color(70, 130, 180);
    private static final Color CBTN         = new Color(60, 120, 170);
    private static final Color BUTTON_HOVER = new Color(80, 140, 190);
    
    private JTextField    usernameField;
    private JPasswordField passwordField;
    private JLabel         messageLabel;
    
    public Login(GUI mainGUI, Battleship game) {
        this.mainGUI = mainGUI;
        this.game    = game;
        
        setLayout(new BorderLayout());
        setBackground(CBG);
        initComponents();
    }
    
    private void initComponents() {
        JPanel center = new JPanel();
        center.setLayout(new BoxLayout(center, BoxLayout.Y_AXIS));
        center.setBackground(CBG);
        center.setBorder(BorderFactory.createEmptyBorder(50, 0, 50, 0));

        JLabel title = new JLabel("BATTLESHIP DINÁMICO");
        title.setFont(new Font("Arial", Font.BOLD, 36));
        title.setForeground(CACC);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel("Bienvenido al juego");
        subtitle.setFont(new Font("Arial", Font.PLAIN, 16));
        subtitle.setForeground(CTEXT);
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JPanel form = createFormPanel();
        form.setAlignmentX(Component.CENTER_ALIGNMENT);

        center.add(title);
        center.add(Box.createRigidArea(new Dimension(0, 10)));
        center.add(subtitle);
        center.add(Box.createRigidArea(new Dimension(0, 50)));
        center.add(form);

        add(center, BorderLayout.CENTER);
    }
    
    private JPanel createFormPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(CPANEL);
        panel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(CACC, 1),
            BorderFactory.createEmptyBorder(30, 40, 30, 40)));
        panel.setMaximumSize(new Dimension(400, 450));
        
        JLabel userLabel = createLabel("Usuario:");
        usernameField = createTextField();
        
        JLabel passLabel = createLabel("Contraseña:");
        passwordField = createPasswordField();
        
        messageLabel = new JLabel(" ");
        messageLabel.setForeground(new Color(255, 100, 100));
        messageLabel.setAlignmentX(Component.CENTER_ALIGNMENT);
        messageLabel.setFont(new Font("Arial", Font.PLAIN, 12));
        
        JButton loginBtn    = createButton("INICIAR SESIÓN");
        loginBtn.addActionListener(e -> handleLogin());
        JButton registerBtn = createButton("CREAR CUENTA");
        registerBtn.setBackground(new Color(80, 90, 105));
        registerBtn.addActionListener(e -> handleRegister());
        JButton exitBtn = createButton("SALIR");
        exitBtn.setBackground(new Color(150, 60, 60));
        exitBtn.addActionListener(e -> System.exit(0));
        
        panel.add(userLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(usernameField);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(passLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 5)));
        panel.add(passwordField);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(messageLabel);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(loginBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(registerBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(exitBtn);
        
        return panel;
    }
    
    private JLabel createLabel(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(CTEXT);
        l.setFont(new Font("Arial", Font.PLAIN, 14));
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        return l;
    }
    
    private JTextField createTextField() {
        JTextField f = new JTextField();
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        f.setFont(new Font("Arial", Font.PLAIN, 14));
        f.setBackground(new Color(50, 54, 65));
        f.setForeground(CTEXT);
        f.setCaretColor(CTEXT);
        f.setBorder(BorderFactory.createCompoundBorder(BorderFactory.createLineBorder(new Color(60, 64, 75), 1), BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        
        return f;
    }
    
    private JPasswordField createPasswordField() {
        JPasswordField f = new JPasswordField();
        f.setMaximumSize(new Dimension(Integer.MAX_VALUE, 35));
        f.setFont(new Font("Arial", Font.PLAIN, 14));
        f.setBackground(new Color(50, 54, 65));
        f.setForeground(CTEXT);
        f.setCaretColor(CTEXT);
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(60, 64, 75), 1),
            BorderFactory.createEmptyBorder(5, 10, 5, 10)));
        return f;
    }
    
    private JButton createButton(String text) {
        JButton b = new JButton(text);
        b.setMaximumSize(new Dimension(Integer.MAX_VALUE, 40));
        b.setFont(new Font("Arial", Font.BOLD, 13));
        b.setForeground(Color.WHITE);
        b.setBackground(CBTN);
        b.setFocusPainted(false);
        b.setBorderPainted(false);
        b.setCursor(new Cursor(Cursor.HAND_CURSOR));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        b.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) { b.setBackground(BUTTON_HOVER); }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e)  { b.setBackground(CBTN); }
        });
        return b;
    }
    
    private void handleLogin() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();
        if (user.isEmpty() || pass.isEmpty()) {
            showMessage("Completa todos los campos", true); return;
        }
        if (game.login(user, pass)) {
            showMessage("¡Login exitoso!", false);
            clearFields();
            mainGUI.showMainMenu();
        } else {
            showMessage("Usuario o contraseña incorrectos", true);
        }
    }
    
    private void handleRegister() {
        String user = usernameField.getText().trim();
        String pass = new String(passwordField.getPassword()).trim();
        if (user.isEmpty() || pass.isEmpty()) {
            showMessage("Completa todos los campos", true); return;
        }
        if (game.createPlayer(user, pass)) {
            showMessage("¡Cuenta creada!", false);
            clearFields();
            mainGUI.showMainMenu();
        } else {
            showMessage("El usuario ya existe", true);
        }
    }
    
    private void showMessage(String msg, boolean error) {
        messageLabel.setText(msg);
        messageLabel.setForeground(error ? new Color(255, 100, 100) : new Color(100, 255, 100));
    }
    
    private void clearFields() {
        usernameField.setText("");
        passwordField.setText("");
        messageLabel.setText(" ");
    }
    
    public void resetPanel() { clearFields(); }
    
}