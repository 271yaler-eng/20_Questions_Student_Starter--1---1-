public class UndoRecord {
    QuestionNode parent;
    boolean wasYes;
    QuestionNode oldLeaf;
    boolean wasRoot;

    public UndoRecord(QuestionNode parent, QuestionNode current, boolean root, boolean yes)
    {
        this.parent = parent;
        this.oldLeaf = current;
        wasRoot = root;
        wasYes = yes;
    }
}
