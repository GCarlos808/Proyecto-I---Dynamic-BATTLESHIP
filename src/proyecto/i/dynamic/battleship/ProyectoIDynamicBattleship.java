package proyecto.i.dynamic.battleship;

import javax.swing.SwingUtilities;
import proyecto.i.dynamic.battleship.gui.GUI;

public class ProyectoIDynamicBattleship {

    public static void main(String[] args) {
        
        SwingUtilities.invokeLater(() -> {
            new GUI();
        });
    }
}
