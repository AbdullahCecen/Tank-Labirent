import javax.swing.*;
import java.awt.*;

public class GameFrame extends JFrame {

    public GameFrame() {
        this.setTitle("Tank Labirent Projesi");
        this.setSize(900, 600);
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setLayout(new BorderLayout());

        // Önce Labirent Panelini oluştur
        MazePanel mazePanel = new MazePanel();
        this.add(mazePanel, BorderLayout.CENTER);

        // Kontrol Panelini oluştur ve ona Labirent Panelini tanıt
        ControlPanel controlPanel = new ControlPanel(mazePanel);
        this.add(controlPanel, BorderLayout.EAST);

        this.setVisible(true);
    }
}
