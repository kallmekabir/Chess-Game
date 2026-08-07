package src;

public class Main {
    public static void main(String[] args) {
        //Main creates the board which goes to game, same board where the game is being run
        //Future updates add different board styles in the Board class (skins)
        Game game = new Game();
        game.start();
    }
}
