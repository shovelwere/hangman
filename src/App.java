import com.shovelwere.hangman.controller.GameController;
import com.shovelwere.hangman.model.HangmanGame;
import com.shovelwere.hangman.view.ConsoleView;

public class App {
    public static void main(String[] args) {
        var game = new HangmanGame();     // or new HangmanGame("fixed") in tests
        var view = new ConsoleView();
        var controller = new GameController(game, view);
        controller.start();               // runs the console loop
    }

}