package src;
import javax.swing.JPanel;
import java.awt.*;
import javax.swing.JLabel;
import javax.swing.ImageIcon;


public class Board {
    private JPanel panel;
    private JPanel[][] boxes;
    private Pieces images;

    public Board() {
        //The Black Panel and boxes to store location of each box in the board
        panel = new JPanel();
        boxes = new JPanel[8][8];
        images = new Pieces("");

        panel.setBackground(Color.BLACK);
        panel.setLayout(new GridLayout(8,8));

        //Odd even colors to arrange different grids for the chessboard
        for(int rows = 0; rows < 8; rows++) {
            for(int cols = 0; cols < 8; cols++) {
                JPanel box = new JPanel();

                if((rows + cols) % 2 == 0) {
                    box.setBackground(new Color(162, 123, 92));
                } else {
                    box.setBackground(new Color(220, 215, 201));
                }
                boxes[rows][cols] = box;
                panel.add(box);
            }
        }
    }

    //Might skip part Jpanel so keep in mind
    public JPanel getPanel() {
        return panel;
    }

    public JPanel getBoxes(int xPos, int yPos) {
        return boxes[xPos][yPos];
    }

    public ImageIcon getHashImages() {

    }

    //Specific panel that is accessed through coordinates, adds a new label with a specific icon
    public void setLabel(int xPos, int yPos, ImageIcon pieceIcon) {
        //Need to fix this, issues with allignment of pieces
        JLabel piece = new JLabel(pieceIcon);
        boxes[yPos][xPos].add(piece);
    }
}
