import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;
import java.util.List;

public class UI {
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

    public static final Deque<String> HANGMAN_PICS_DEQUE = new ArrayDeque<>();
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


    static void fillHangmanPics(){
        HANGMAN_PICS_DEQUE.addAll(HANGMAN_PICS_LIST);
    }

    public static void printNextPic(){
        System.out.println(HANGMAN_PICS_DEQUE.getFirst());
    }

    public static void printLogo(){
        System.out.println(LOGO);
    }

}