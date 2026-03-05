import java.util.ArrayList;
import java.util.List;

public class HangmanGame {
    private final StringBuilder placeholder;
    private boolean playerWon;
    private boolean isGameOver;
    private final String secretWord;
    private final StringBuilder guessedLetters ;
    private final List<String> wrongLetters;
    private int lives;

    HangmanGame(){
        this.placeholder = new StringBuilder();
        this.playerWon = false;
        this.isGameOver = false;
        this.lives = 6;
        this.secretWord = Wordlist.getRandomWord();
        this.guessedLetters = new StringBuilder();
        this.wrongLetters  = new ArrayList<>();
        UI.fillHangmanPics();
    }

    public String getSecretWord() {
        return secretWord;
    }

    public boolean playerWon() {
        return playerWon;
    }

    public boolean gameOver() {
        return isGameOver;
    }

    public void printRemainingLives(){
        System.out.println("=".repeat(20) + lives + "/6 LIVES LEFT" + "=".repeat(20));
        UI.printNextPic();
    }

    public  String maskSecret(){
        if (placeholder.isEmpty()) {
            placeholder.append("_".repeat(secretWord.length()));
        }
        return placeholder.toString();
    }

    public  void isGuessCorrect(String guess){
        boolean scored = false;
        for (int i = 0; i < secretWord.length(); i++){
            String c = Character.toString(secretWord.charAt(i));
            if (guess.equals(c)) {
                placeholder.replace(i, i+1,c);
                scored = true;
            }
        }
        handleScore(scored, guess);

    }

    private void handleScore(boolean scored, String guess){
        if (scored){
            guessedLetters.append(guess);
        }else{
            System.out.println("You guessed " + guess + ", that's not in the word. You lose a life.");
            lives--;
            UI.HANGMAN_PICS_DEQUE.pop();
            wrongLetters.add(guess);
        }
    }

    public boolean isGuessRepeated(String guess){
        if (guessedLetters.toString().contains(guess) || wrongLetters.contains(guess)){
            System.out.println("You already guessed this letter. Please try again.");
            return true;
        }
        return false;
    }

    public void checkGameOver(){

        if (placeholder.toString().equals(secretWord)){
            playerWon = true;
            isGameOver = true;
        }
        if (lives == 0){
            isGameOver = true;
        }
    }
}
