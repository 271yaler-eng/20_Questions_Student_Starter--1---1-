import java.io.PrintStream;
import java.util.Scanner;
import java.util.Stack;

/**
 * A yes/no guessing game represented as a binary DECISION tree.
 * YES is the left branch; NO is the right branch.
 * This is NOT a binary search tree: there is no < or > ordering rule.
 */
public class QuestionTree{
    private QuestionNode root;
    private Stack<UndoRecord> undoStack = new Stack<>();
    private final Scanner console;

    public QuestionTree(Scanner console) {
        this.console = console;
        root = new QuestionNode("computer");
    }

    // PROVIDED: input helpers
    public boolean yesTo(String prompt) {
        while (true) {
            System.out.print(prompt + " (y/n)? ");
            String response = console.nextLine().trim().toLowerCase();
            if (response.equals("y")) return true;
            if (response.equals("n")) return false;
            System.out.println("Please type y or n.");
        }
    }

    private String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String answer = console.nextLine().trim();
            if (!answer.isEmpty()) return answer;
            System.out.println("Please enter some text.");
        }
    }

    public void undo()
    {
        if(!undoStack.isEmpty())
        {
            UndoRecord undo = undoStack.pop();
            if(undo.wasRoot)
            {
                root = undo.oldLeaf;
            }
            else if(!undo.wasRoot)
            {
                if(undo.wasYes)
                {
                    undo.parent.yes = undo.oldLeaf;
                }
                else
                {
                    undo.parent.no = undo.oldLeaf;
                }
            }
        }
        else
        {
            System.out.println("There are no learning operations to undo.");
        }
    }

    /**
     * TODO 2: Play ONE round without recursion.
     * Use current, parent, and a boolean recording whether the most recent
     * step from parent used its YES branch.
     *
     * - Walk from root until current is an answer (leaf).
     * - At a question node, ask current.text; YES follows current.yes;
     *   NO follows current.no.
     * - At the leaf, ask "Is your object <answer>?".
     * - If correct, celebrate. If wrong, call learn(current).
     * - Replace the old leaf with the QuestionNode returned by learn.
     *   IMPORTANT: When parent == null, replace root instead.
     */
    public void askQuestions() {
        QuestionNode parent = null;
        QuestionNode current = root;
        boolean yes = false;
        QuestionNode replaced = null;
        boolean reconnect = false;
        

        while(!current.isLeaf())
        {
            System.out.println("Question: " + current.text);

            boolean answer = yesTo(current.text);
            if(answer)
            {
                parent = current;
                current = current.yes;
                yes = true;
            }
            else
            {
                parent = current;
                current = current.no;
                yes = false;
            }
        }
        String prompt = "Is your object " + current.text + "?";
        boolean correct = yesTo(prompt);
        if(correct)
        {
            System.out.println("Success!!");
            reconnect = false;
        }
        else if(!correct)
        {
            replaced = learn(current);
            reconnect = true;
            undoStack.push(new UndoRecord(parent, current, parent == null, yes));
        }

        if(reconnect && parent == null)
        {
            root = replaced;
        }
        else if(reconnect && parent != null)
        {
            if(yes)
            {
                parent.yes = replaced;
            }
            else if(!yes)
            {
                parent.no = replaced;
            }
        }
        // YOUR CODE HERE
    }

    /**
     * TODO 3: Create and return a NEW question node that replaces oldLeaf.
     * Keep oldLeaf intact. One child must be oldLeaf, the other a new answer.
     * The answer to the distinguishing question must be opposite for oldLeaf.
     * The user tells you whether the NEW answer belongs on YES or NO.
     */
    private QuestionNode learn(QuestionNode oldLeaf) {
        String newAnswer = readNonEmpty("What was your object? ");
        String question = readNonEmpty("Give a yes/no question that distinguishes "
                + newAnswer + " from " + oldLeaf.text + ": ");
        boolean newAnswerIsYes = yesTo("For " + newAnswer + ", is the answer YES");
        QuestionNode a = new QuestionNode(newAnswer);
        QuestionNode q = new QuestionNode(question);
        if(newAnswerIsYes)
        {
            q.yes = a;
            q.no = oldLeaf;
        }
        else
        {
            q.yes = oldLeaf;
            q.no = a;
        }
        // YOUR CODE HERE: create the new answer leaf and question node,
        // attach both children in the correct order, return the question node.
        return q; // REPLACE THIS LINE
    }

    // PROVIDED: restore a previous game from a preorder text file.
    // You do NOT have to write this recursive loading algorithm.
    public void read(Scanner input) {
        if (!input.hasNextLine()) return; // Empty file: keep default root.
        try {
            QuestionNode restored = readNode(input);
            if (input.hasNextLine()) {
                throw new IllegalArgumentException("Extra lines after complete tree");
            }
            root = restored;
        } catch (IllegalArgumentException ex) {
            System.out.println("Invalid saved tree (" + ex.getMessage()
                    + "). Starting again with computer.");
            root = new QuestionNode("computer");
        }
    }

    private QuestionNode readNode(Scanner input) {
        if (!input.hasNextLine()) throw new IllegalArgumentException("Missing A:/Q: tag");
        String tag = input.nextLine().trim();
        if (!input.hasNextLine()) throw new IllegalArgumentException("Missing node text");
        String value = input.nextLine().trim();
        if (value.isEmpty()) throw new IllegalArgumentException("Empty node text");

        QuestionNode node = new QuestionNode(value);
        if (tag.equals("A:")) return node;
        if (tag.equals("Q:")) {
            node.yes = readNode(input);
            node.no = readNode(input);
            return node;
        }
        throw new IllegalArgumentException("Unknown tag: " + tag);
    }

    // PROVIDED wrapper: QuestionMain calls this after each game.
    public void write(PrintStream out) {
        writeNode(out, root);
    }

    /**
     * TODO 4 (REQUIRED): Save in preorder using a Stack<QuestionNode>.
     * NO recursion is needed for the main assignment.
     *
     * Preorder visits CURRENT -> YES -> NO. Because a stack is LIFO,
     * push the NO child before the YES child so YES is processed first.
     *
     * Steps:
     * 1. Create an empty Stack<QuestionNode> and push node if not null.
     * 2. While it is not empty, pop one node.
     * 3. If it is a leaf, write "A:" then its answer text.
     * 4. Otherwise write "Q:" then the question text and push children
     *    in NO-then-YES order (do not push nulls).
     * Print each tag and text on a separate line; no blank lines.
     */
    private void writeNode(PrintStream out, QuestionNode node) {
        Stack<QuestionNode> questions = new Stack<>();
        QuestionNode current = null;
        if(node != null)
        {
            questions.push(node);
        }
        while(!questions.isEmpty())
        {
            current = questions.pop();
            if(current.isLeaf())
            {
                out.println("A: ");
                out.println(current.text);
            }
            else
            {
                out.println("Q: ");
                out.println(current.text);
                if(current.no != null)
                {
                    questions.push(current.no);
                }
                if(current.yes != null)
                {
                    questions.push(current.yes);
                }
            }
        }
        // YOUR CODE HERE: iterative preorder using a stack.
    }

    // OPTIONAL ENRICHMENT ONLY (not a complete 5-point extension):
    // this does not affect normal saving.
    // You may implement recursive preorder below and compare its output
    // to the required stack-based version.
    public void writeRecursive(PrintStream out) {
        writeNodeRecursive(out, root);
    }

    private void writeNodeRecursive(PrintStream out, QuestionNode node) {
        // OPTIONAL STRETCH: write preorder recursively. Not required.
    }
}