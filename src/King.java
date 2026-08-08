package src;
import javax.swing.ImageIcon;

public class King extends Pieces{
    
    public King(PieceColor col) {
        super((col == PieceColor.BLACK) ? new ImageIcon("Images/Black King.png") : new ImageIcon("Images/White King.png"));
    }
}
