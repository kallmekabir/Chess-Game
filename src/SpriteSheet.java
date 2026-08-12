package src;
import java.awt.image.BufferedImage;

/**
 * SpriteSheet sends the image to specific pieces through getter method and specific pieces send in their images
 * SpriteSheet
 */
public class SpriteSheet {

    public BufferedImage spriteSheet;

    public SpriteSheet(BufferedImage img) {
        this.spriteSheet = img;
    }

    public BufferedImage grabSprite(int x, int y, int width, int height) {
        BufferedImage sprite = spriteSheet.getSubimage(x, y, width, height);
        return sprite;
    }
    
}
