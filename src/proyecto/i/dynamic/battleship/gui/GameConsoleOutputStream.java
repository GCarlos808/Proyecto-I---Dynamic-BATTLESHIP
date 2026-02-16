package proyecto.i.dynamic.battleship.gui;

import javax.swing.*;
import javax.swing.text.Document;
import java.io.OutputStream;

public class GameConsoleOutputStream extends OutputStream {
    
    private final JTextArea     textArea;
    private final StringBuilder buffer;
    
    public GameConsoleOutputStream(JTextArea textArea) {
        this.textArea = textArea;
        this.buffer   = new StringBuilder();
    }
    
    @Override
    public void write(int b) {
        buffer.append((char) b);
        if (b == '\n') {
            flushBuffer();
        }
    }
    
    @Override
    public void flush() {
        flushBuffer();
    }
    
    private void flushBuffer() {
        if (buffer.length() == 0) return;
        final String text = buffer.toString();
        buffer.setLength(0);
        
        SwingUtilities.invokeLater(() -> {
            textArea.append(text);
            Document doc = textArea.getDocument();
            textArea.setCaretPosition(doc.getLength());
        });
    }
}