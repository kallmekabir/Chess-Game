import javax.swing.JFrame;
import javax.swing.JPanel;
import java.awt.*;


public class Board {
    private JPanel panel;

    public Board() {
        panel = new JPanel();
        panel.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(8,8));

        //Odd even to arrange different grids for the chessboard
        for(int rows = 0; rows < 8; rows++) {
            for(int cols = 0; cols < 8; cols++) {
                JPanel box = new JPanel();

                if((rows + cols) % 2 == 0) {
                    box.setBackground(new Color(162, 123, 92));
                } else {
                    box.setBackground(new Color(220, 215, 201));
                }
                panel.add(box);
            }
        }
    }

    public JPanel getPanel() {
        return panel;
    }
    public static void main(String[] args) {
        //A board object to acess the methods
        Board board = new Board();

        JFrame frame = new JFrame("Chess Simulation");
        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.add(board.getPanel());
        frame.setResizable(false);
        frame.setVisible(true);

    }
}
