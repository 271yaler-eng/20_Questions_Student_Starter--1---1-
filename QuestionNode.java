/**
 * One node in a binary DECISION tree (not a binary search tree).
 * Question nodes have a yes and a no child. Answer nodes have no children.
 * The fields are package-private so QuestionTree can access them directly.
 */
public class QuestionNode {
    String text;
    QuestionNode yes;
    QuestionNode no;

    // TODO 1A: Store text. A new node should start with no children.
    public QuestionNode(String text) {
        this.text = text;
        yes = null;
        no = null;
    }

    // TODO 1B: Return true when this is an answer node (no children).
    public boolean isLeaf() {
        if(yes == null && no == null)
        {
            return true;
        }
        else{
            return false;
        }
    }
}
