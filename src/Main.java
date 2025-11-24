import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Swing uygulamalarını Event Dispatch Thread içinde başlatmak best practice'dir.
        SwingUtilities.invokeLater(() -> {
            new GameFrame();
        });
    }
}