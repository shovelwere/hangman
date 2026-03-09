package com.shovelwere.hangman.controller;

import com.shovelwere.hangman.model.HangmanGame;
import com.shovelwere.hangman.view.ConsoleView;
import java.util.Scanner;

public class GameController {
    private final HangmanGame game;
    private final ConsoleView view;

    public GameController(HangmanGame game, ConsoleView view) {
        this.game = game;
        this.view = view;
    }

    public void start() {
        view.renderLogo();

        try (Scanner scanner = new Scanner(System.in)) {
            while (game.isRunning()) {
                view.renderPromptMaskedWord(game.mask());

                String guess;
                boolean valid;
                do {
                    view.renderAskInput();
                    guess = scanner.nextLine().trim().toLowerCase();

                    valid = game.validateGuess(guess);
                    view.renderMessage(game.pullMessage());  // validation feedback
                } while (!valid);

                game.applyGuess(guess);
                view.renderMessage(game.pullMessage());      // result feedback

                view.renderLives(game.getLives());
                view.renderHangman(game.getLives());
            }

            view.renderGameOver(game.getState(), game.getSecretWord());
        }
    }
}
