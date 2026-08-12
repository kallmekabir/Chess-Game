package src;

public class King extends Pieces {
    
    public King(PieceColor col) {
        super((col == PieceColor.BLACK) ? "Black King" : "White King");
    }
}
