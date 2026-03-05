import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        HangmanGame game = new HangmanGame();
        UI.printLogo();

        while (!game.gameOver()){
            System.out.println("Word to guess: " + game.maskSecret());
            System.out.print("Guess a letter: ");
            String guess = scanner.nextLine();
            if (game.isGuessRepeated(guess)) continue;
            game.isGuessCorrect(guess);
            game.printRemainingLives();
            game.checkGameOver();
        }

        if (game.playerWon()){
            System.out.println("You guessed the word!");
        }else{
            System.out.println("You lost! The secret word was: " + game.getSecretWord());
        }

        scanner.close();
    }
}