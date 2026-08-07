package src;
import javax.swing.ImageIcon;
import java.awt.Image;

public abstract class Pieces {
    private ImageIcon piece;

    public Pieces(ImageIcon piece) {

        //Just test might remove cuz its GPT testing
        Image image = piece.getImage();
        Image scaled = image.getScaledInstance(60, 60, Image.SCALE_SMOOTH);
        this.piece = new ImageIcon(scaled);
    }

    public ImageIcon getPiece() {
        return piece;
    }
}