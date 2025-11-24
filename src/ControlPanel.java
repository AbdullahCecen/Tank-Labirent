import javax.swing.*;
import java.awt.*;

public class ControlPanel extends JPanel {
    private JTextField txtRows;
    private JTextField txtCols;
    private MazePanel mazePanel; // İletişim kuracağı paneli tanımalı

    // Constructor'da MazePanel'i parametre olarak alıyoruz
    public ControlPanel(MazePanel mazePanel) {
        this.mazePanel = mazePanel;

        this.setPreferredSize(new Dimension(200, 600));
        this.setLayout(null);

        JLabel lblEn = new JLabel("En:");
        lblEn.setBounds(20, 20, 50, 25);
        this.add(lblEn);

        txtRows = new JTextField("10");
        txtRows.setBounds(50, 20, 50, 25);
        this.add(txtRows);

        JLabel lblBoy = new JLabel("Boy:");
        lblBoy.setBounds(110, 20, 50, 25);
        this.add(lblBoy);

        txtCols = new JTextField("10");
        txtCols.setBounds(140, 20, 50, 25);
        this.add(txtCols);

        JButton btnCiz = new JButton("Çiz");
        btnCiz.setBounds(50, 60, 100, 30);
        this.add(btnCiz);

        JButton btnBasla = new JButton("Başla");
        btnBasla.setBounds(50, 100, 100, 30);
        this.add(btnBasla);

        // --- BUTON AKSİYONLARI ---

        btnCiz.addActionListener(e -> {
            try {
                int r = Integer.parseInt(txtRows.getText());
                int c = Integer.parseInt(txtCols.getText());
                // MazePanel'e "kendini çiz" emri veriyoruz
                mazePanel.createMaze(r, c);
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Lütfen sayı giriniz.");
            }
        });

        btnBasla.addActionListener(e -> {
            // MazePanel'e "yolu bul" emri veriyoruz
            mazePanel.findPath();
        });
    }
}