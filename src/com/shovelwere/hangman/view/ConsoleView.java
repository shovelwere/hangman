package com.shovelwere.hangman.view;

import com.shovelwere.hangman.model.enums.GameState;

import java.util.Arrays;
import java.util.List;

public class ConsoleView {
    public static final String LOGO = """
             _                                            \s
            | |                                           \s
            | |__   __ _ _ __   __ _ _ __ ___   __ _ _ __ \s
            | '_ \\ / _' | '_ \\ / _' | '_ ' _ \\ / _' | '_ \\\s
            | | | | (_| | | | | (_| | | | | | | (_| | | | |
            |_| |_|\\__,_|_| |_|\\__, |_| |_| |_|\\__,_|_| |_|
                                __/ |                     \s
                               |___/
            """;

    private static final List<String> HANGMAN_PICS_LIST = Arrays.asList(
            """
               +---+
               |   |
                   |
                   |
                   |
                   |
             =========
""",
            """
               +---+
               |   |
               O   |
                   |
                   |
                   |
             =========
            """,
            """
              +---+
              |   |
              O   |
              |   |
                  |
                  |
            =========
            """
                    ,
            """
                     +---+
                      |   |
                      O   |
                     /|   |
                          |
                          |
                    ========
                    """
            ,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                          |
                          |
                    =========
                    """
            ,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                     /    |
                          |
                    ========
                    """,
            """
                      +---+
                      |   |
                      O   |
                     /|\\  |
                     / \\  |
                          |
                    =========
                   """
    );


    public void renderHangman(int lives){
        System.out.println(HANGMAN_PICS_LIST.get(6 - lives));
    }

    public void renderLives(int lives){
        System.out.println("=".repeat(20) + lives + "/6 LIVES LEFT" + "=".repeat(20));
    }

    public void renderLogo(){
        System.out.println(LOGO);
    }

    public void renderGameOver(GameState state, String secretWord){
        if (state == GameState.WON){
            System.out.println(secretWord);
            System.out.println("You guessed the word!");
        }else{
            System.out.println("You lost! The secret word was: " + secretWord);
        }
    }

    public void renderMessage(String message){
        if (message != null) System.out.println(message);
    }

    public void renderPromptMaskedWord(String masked){
        System.out.println("Word to guess: " + masked);
    }

    public void renderAskInput(){
        System.out.print("Guess a letter: ");
    }

}