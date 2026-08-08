package src;
import javax.swing.ImageIcon;
import java.awt.Image;

/**
 * Pieces class is responsible for putting together each individual chess piece along with correct size
 */
public abstract class Pieces {
    private ImageIcon piece;

    public Pieces(ImageIcon piece) {

        //Just test might remove cuz its GPT testing
        //Need to HEavily fix the textering which should be done AFTER image buffered rendering
        Image image = piece.getImage();
        Image scaled = image.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        this.piece = new ImageIcon(scaled);
    }

    public ImageIcon getPiece() {
        return piece;
    }
}