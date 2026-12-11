import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintStream;
import java.util.Scanner;

/**
 * PROVIDED driver. The game automatically loads its previous tree at startup
 * and saves its current tree after EVERY round.
 * Core: do not modify thn
 * file. Extensions may add menus or commands here.
 */
public class QuestionMain {
    public static final String DEFAULT_FILE = "data/questions.txt";

    public static void main(String[] args) {
        String path = args.length > 0 ? args[0] : DEFAULT_FILE;
        File file = new File(path);
        Scanner console = new Scanner(System.in);
        QuestionTree game = new QuestionTree(console);

        System.out.println("20 Questions: a Learning Binary Decision Tree");
        if (file.isFile()) {
            try (Scanner saved = new Scanner(file)) {
                game.read(saved);
                System.out.println("Read previous game from " + path);
            } catch (FileNotFoundException e) {
                System.out.println("Could not read saved file; using initial answer.");
            }
        } else {
            System.out.println("No saved game yet; starting with computer.");
        }

        boolean again;
        do {
            System.out.println("\nThink of an object. I will try to guess it.");
            game.askQuestions();
            boolean undo = game.yesTo("Would you like to undo your last learning operation");
            if(undo)
            {
                game.undo();
            }
            save(game, file);
            again = game.yesTo("Would you like to play again");
        } while (again);

        System.out.println("Thanks for playing!");
    }

    private static void save(QuestionTree game, File file) {
        File folder = file.getAbsoluteFile().getParentFile();
        if (folder != null && !folder.exists() && !folder.mkdirs()) {
            System.out.println("Warning: could not create folder " + folder);
            return;
        }
        try (PrintStream out = new PrintStream(file)) {
            game.write(out);
            System.out.println("Saved knowledge to " + file.getPath());
        } catch (FileNotFoundException e) {
            System.out.println("Warning: could not save knowledge to " + file.getPath());
        }
    }
}
