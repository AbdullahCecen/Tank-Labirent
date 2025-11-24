import javax.swing.*;
import java.awt.*;
import java.util.LinkedList;
import java.util.Queue;

public class MazePanel extends JPanel {
    private JButton[][] buttons;
    private int[][] mapValues; // 0: Boş, -1: Duvar
    private int rows;
    private int cols;

    public MazePanel() {
        this.setBackground(Color.LIGHT_GRAY);
    }

    // Labirenti çizen metod
    public void createMaze(int r, int c) {
        this.rows = r;
        this.cols = c;
        this.removeAll(); // Eski butonları sil
        this.setLayout(new GridLayout(rows, cols));

        buttons = new JButton[rows][cols];
        mapValues = new int[rows][cols];

        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                JButton btn = new JButton();
                btn.setBackground(Color.WHITE);

                // Kenarları duvar yap
                if (i == 0 || j == 0 || i == rows - 1 || j == cols - 1) {
                    btn.setBackground(Color.DARK_GRAY);
                    mapValues[i][j] = -1;
                } else {
                    mapValues[i][j] = 0;

                    // Tıklama olayı
                    final int rIndex = i;
                    final int cIndex = j;
                    btn.addActionListener(e -> toggleWall(btn, rIndex, cIndex));
                }
                buttons[i][j] = btn;
                this.add(btn);
            }
        }
        this.revalidate();
        this.repaint();
    }

    // Duvar ekle/kaldır
    private void toggleWall(JButton btn, int r, int c) {
        if (mapValues[r][c] == 0) {
            btn.setBackground(Color.BLACK);
            mapValues[r][c] = -1;
        } else if (mapValues[r][c] == -1) {
            btn.setBackground(Color.WHITE);
            mapValues[r][c] = 0;
        }
    }

    // Algoritmayı çalıştıran metod
    public void findPath() {
        if (mapValues == null) return;

        int startX = 1, startY = 1;
        int endX = rows - 2, endY = cols - 2;

        Queue<Point> queue = new LinkedList<>();
        queue.add(new Point(startX, startY));
        mapValues[startX][startY] = 1;
        buttons[startX][startY].setText("1");

        boolean found = false;

        // --- 1. DALGA YAYILIMI (Adım sayma) ---
        while (!queue.isEmpty()) {
            Point p = queue.poll();
            if (p.x == endX && p.y == endY) {
                found = true;
                break;
            }

            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            for (int i = 0; i < 4; i++) {
                int nx = p.x + dx[i];
                int ny = p.y + dy[i];

                if (mapValues[nx][ny] == 0) {
                    mapValues[nx][ny] = mapValues[p.x][p.y] + 1;
                    buttons[nx][ny].setText(String.valueOf(mapValues[nx][ny]));
                    queue.add(new Point(nx, ny));
                }
            }
        }

        if (!found) {
            JOptionPane.showMessageDialog(this, "Yol Bulunamadı!");
            return;
        }

        // --- 2. GERİYE İZ SÜRME (Kırmızı yol) ---
        int curX = endX;
        int curY = endY;
        while (mapValues[curX][curY] > 1) {
            buttons[curX][curY].setBackground(Color.RED);
            int currentVal = mapValues[curX][curY];

            int[] dx = {0, 0, 1, -1};
            int[] dy = {1, -1, 0, 0};

            for (int i = 0; i < 4; i++) {
                int nx = curX + dx[i];
                int ny = curY + dy[i];
                if (mapValues[nx][ny] == currentVal - 1) {
                    curX = nx;
                    curY = ny;
                    break;
                }
            }
        }
        buttons[startX][startY].setBackground(Color.RED);
    }
}