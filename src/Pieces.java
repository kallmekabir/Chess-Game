package src;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.HashMap;

import javax.swing.ImageIcon;

/**
 * Pieces class is responsible for putting together each individual chess piece along with correct size
 */
public abstract class Pieces {
    private BufferedImage sprite;
    HashMap<String, ImageIcon> pieces = new HashMap<>(); 

    //Rather than IMageIcon, take String values like Black Knight or White Rook and that acts like an ID where each 
    //buffered iamge is storted maybe in Hashmap
    public Pieces(String piece) {
        BufferedImageLoader loader = new BufferedImageLoader();
        BufferedImage spriteSheet = null;
        try {
            spriteSheet = loader.loadImage("Chess Set.jpeg");
        } catch (IOException e) {
            System.out.println("The image didn't work buddy");
            e.printStackTrace();
        }
        SpriteSheet ss = new SpriteSheet(spriteSheet);

        if(piece.equals("Black King")) {
            sprite = ss.grabSprite(0, 0, 20, 25);
            pieces.put(piece,new ImageIcon(sprite));
        }
    }

    //public void imageInit() {
        
    //}

    //Returns list of cropped images for the Board class to place approporatly
    public HashMap<String,ImageIcon> getPiece() {
        return pieces;
    }
}