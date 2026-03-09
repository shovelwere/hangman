package com.shovelwere.hangman.model;

import com.shovelwere.hangman.model.enums.GameState;

import java.util.HashSet;
import java.util.Set;

public class HangmanGame {
    private final StringBuilder placeholder = new StringBuilder();
    private GameState state = GameState.RUNNING;
    private final String secretWord;
    private final Set<Character> guessedLetters = new HashSet<>();;
    private int lives = 6;
    private String pendingMessage;

    public boolean isRunning() {
        return state == GameState.RUNNING;
    }

    public GameState getState() {
        return state;
    }

    public int getLives() {
        return lives;
    }

    public String getSecretWord(){
        return secretWord;
    }

    public String pullMessage(){
        String msg = pendingMessage;
        pendingMessage = null; // limpar ultima mensagem
        return msg;
    }

    public HangmanGame(){
        this.secretWord = Wordlist.getRandomWord();
    }

    public String mask(){
        if (placeholder.isEmpty()) {
            placeholder.append("_".repeat(secretWord.length()));
        }
        return placeholder.toString();
    }

    public void applyGuess(String guess){
        pendingMessage = null;
        boolean scored = false;
        char guessChar = guess.charAt(0);
        guessedLetters.add(guess.charAt(0));
        for (int i = 0; i < secretWord.length(); i++){
            if (secretWord.charAt(i) == guessChar){
                placeholder.setCharAt(i, guessChar);
                scored = true;
            }
        }
        handleScore(scored, guess);

    }

    private void handleScore(boolean scored, String guess){
        if (!scored){
            pendingMessage = "You guessed " + guess + ", that's not in the word. You lose a life.";
            lives--;
        }
        if (placeholder.toString().equals(secretWord)){
            state = GameState.WON;
        }
        if (lives == 0){
            state = GameState.LOST;
        }
    }


    public boolean validateGuess(String guess){
        if (guessedLetters.contains(guess.charAt(0))){
            pendingMessage = "You already guessed this letter. Please try again.";
            return false;
        }else if(guess.length() > 1 || guess == null || guess.isEmpty()){
            pendingMessage = "Invalid input. Please type only one character per guess.";
            return false;
        }else{
            return true;
        }
    }

}
