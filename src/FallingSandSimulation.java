import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class FallingSandSimulation extends JPanel implements MouseListener, MouseMotionListener {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private static final int CELL_SIZE = 4;
    private static final int COLS = WIDTH / CELL_SIZE;
    private static final int ROWS = HEIGHT / CELL_SIZE;

    private int[][] grid;
    private static final int EMPTY = 0;
    private static final int SAND = 1;

    public FallingSandSimulation() {
        grid = new int[ROWS][COLS];
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setBackground(Color.BLACK);
        addMouseListener(this);
        addMouseMotionListener(this);

        // Start simulation timer
        Timer timer = new Timer(16, e -> {
            update();
            repaint();
        });
        timer.start();
    }

    private void update() {
        // Process from bottom to top to avoid double-processing
        for (int row = ROWS - 2; row >= 0; row--) {
            for (int col = 0; col < COLS; col++) {
                if (grid[row][col] == SAND) {
                    // Try to fall straight down
                    if (grid[row + 1][col] == EMPTY) {
                        grid[row + 1][col] = SAND;
                        grid[row][col] = EMPTY;
                    }
                    // Try to fall diagonally left
                    else if (col > 0 && grid[row + 1][col - 1] == EMPTY) {
                        grid[row + 1][col - 1] = SAND;
                        grid[row][col] = EMPTY;
                    }
                    // Try to fall diagonally right
                    else if (col < COLS - 1 && grid[row + 1][col + 1] == EMPTY) {
                        grid[row + 1][col + 1] = SAND;
                        grid[row][col] = EMPTY;
                    }
                }
            }
        }
    }

    private void addSand(int x, int y) {
        int col = x / CELL_SIZE;
        int row = y / CELL_SIZE;

        if (row >= 0 && row < ROWS && col >= 0 && col < COLS) {
            grid[row][col] = SAND;
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);

        g.setColor(new Color(194, 178, 128));
        for (int row = 0; row < ROWS; row++) {
            for (int col = 0; col < COLS; col++) {
                if (grid[row][col] == SAND) {
                    g.fillRect(col * CELL_SIZE, row * CELL_SIZE, CELL_SIZE, CELL_SIZE);
                }
            }
        }
    }

    @Override
    public void mousePressed(MouseEvent e) {
        addSand(e.getX(), e.getY());
    }

    @Override
    public void mouseDragged(MouseEvent e) {
        addSand(e.getX(), e.getY());
    }

    @Override
    public void mouseClicked(MouseEvent e) {}

    @Override
    public void mouseReleased(MouseEvent e) {}

    @Override
    public void mouseEntered(MouseEvent e) {}

    @Override
    public void mouseExited(MouseEvent e) {}

    @Override
    public void mouseMoved(MouseEvent e) {}

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Falling Sand Simulation");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(new FallingSandSimulation());
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}