package src;
import javax.swing.JFrame;


public class Game {
    private Board board;
    private JFrame frame;

    public Game() {
        //Creation of new Board, maybe Game has a different class in the future called Skins to customize boards!!!
        board = new Board();


        //GPT Recommendation: One thing I'd consider later, not now, is separating the JFrame into something like ChessWindow. Then Game wouldn't deal with Swing at all
        frame = new JFrame("Chess Simulation");
        frame.setSize(600,600);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setResizable(false);

        frame.add(board.getPanel());
    }

    //Not used (I think)
    public Game(Board board) {
        this.board = board;
    }

    public void start() {
        //Sends in static color objects rather Strings
        Pieces bKing = new King(PieceColor.BLACK);
        Pieces wKing = new King(PieceColor.WHITE);
        board.setLabel(3, 0, bKing.getPiece());
        board.setLabel(3, 7, wKing.getPiece());
        
        frame.setVisible(true);
    }
}
