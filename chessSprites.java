import javax.swing.*;
import java.awt.*;
import java.awt.geom.Path2D;

public class ChessSprites extends JFrame {
    public ChessSprites() {
        setTitle("Chess Piece Sprites with Path Drawing");
        setSize(800, 600);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        add(new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

                // Draw background
                g2.setColor(Color.WHITE);
                g2.fillRect(0, 0, getWidth(), getHeight());

                // Draw Rook
                drawRook(g2, 100, 100);
                // Draw Knight
                drawKnight(g2, 300, 100);

                // Description of Rook
                g2.setColor(Color.BLUE);
                g2.setFont(new Font("Arial", Font.BOLD, 16));
                g2.drawString("Rook: Moves any number of squares vertically or horizontally, " +
                              "cannot jump over other pieces.", 100, 300);

                // Draw a decorative path
                drawDecorativePath(g2, 500, 100, Color.ORANGE);
            }

            private void drawRook(Graphics2D g2, int x, int y) {
                Path2D rookPath = new Path2D() {
                    @Override
                    public void draw(Graphics2D g) {
                        g.setColor(Color.BLACK);
                        g.fillOval(x, y, 40, 40);
                        g.drawLine(x + 10, y, x + 10, y + 40);
                        g.drawLine(x + 30, y, x + 30, y + 40);
                        g.drawLine(x, y + 20, x + 40, y + 20);
                    }
                };
                g2.draw(rookPath);
            }

            private void drawKnight(Graphics2D g2, int x, int y) {
                Path2D knightPath = new Path2D() {
                    @Override
                    public void draw(Graphics2D g) {
                        g.setColor(Color.BLACK);
                        g.fillOval(x, y, 40, 40);
                        g.fillOval(x + 10, y + 10, 10, 10);
                        g.fillOval(x + 30, y + 10, 10, 10);
                        g.fillOval(x + 15, y + 30, 15, 15);
                    }
                };
                g2.draw(knightPath);
            }

            private void drawDecorativePath(Graphics2D g2, int x, int y, Color color) {
                Path2D path = new Path2D() {
                    @Override
                    public void draw(Graphics2D g) {
                        g.setColor(color);
                        g.setStroke(new BasicStroke(5));
                        g.moveTo(x, y);
                        g.lineTo(x + 100, y + 50);
                        g.lineTo(x + 200, y + 100);
                        g.lineTo(x + 300, y + 50);
                        g.lineTo(x + 400, y + 100);
                    }
                };
                g2.draw(path);
            }
        });
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ChessSprites().setVisible(true));
    }
}
