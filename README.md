# 20 Questions — Learning Binary Decision Tree

Name: [your name]  
Partner (if applicable): [name or none]

## Project overview
Briefly describe the goal of your game and the data structure it uses.

## How to run
From this folder:
```bash
javac QuestionNode.java QuestionTree.java QuestionMain.java
java QuestionMain
```
Use `java QuestionMain data/other-knowledge.txt` to choose another save file.
The game saves `data/questions.txt` after **every** round and loads it when launched again.

### Protecting your test data
Save a backup of `data/questions.txt` **before** you begin experimenting with
new answers or extensions. To reset the original game, **exit the program**
and replace `data/questions.txt` with exactly these two lines:
```text
A:
computer
```
Then restart. Do not edit the file while the game is running, because its next
automatic save will overwrite your changes. Keep your **final learned tree**
(with at least three answer leaves) in your submitted repository.

## Core algorithm explanation
Explain how you (1) traverse the YES/NO branches, (2) use the
question node returned by `learn(oldLeaf)` to replace a leaf at root or via
its parent, and (3) save nodes in preorder using `Stack<QuestionNode>`.
1. I traverse the YES/NO branches iteratively until I encouter a leaf, or if the only node in the binary decision tree is the root. While the current node that I'm at is not a traversal, I ask a question, and based on the answer being 'y' or 'n', I assign the parent node to the current node, I change the current node to either the yes node or no node, and then I set a boolean variable to true or false depending on if the new node I'm traversing to is the yes or no node of the current node. 
2. If the leaf node is not the object you're thinking of, learn(current) is called, the user enters a new question, and that is assigned to an individual questionNode, and the replacement boolean is set to true. After that, if the reconnect boolean is true, and if the current node is the root, then the root gets changed to the individual questionNode. 

## Testing performed
List at least FIVE actual manual tests, what you expected, and what happened.
Include these critical cases: replacing the root, replacing a YES-side leaf,
replacing a NO-side leaf, and restarting to check persistence.

## Extension (5 points)
Name the extension, explain why it is meaningful, identify any additional
files or methods changed, and describe how you tested it. Early finishers and
partners may choose a more ambitious feature or combine related improvements.
Cosmetic changes or recursive saving alone do not earn the full 5 points.

## Contributions (if partnered)
State what each partner implemented or tested. Both partners must understand
all parts of the completed game.

## Sources and academic integrity
Cite any permitted outside resources. Your code must be your own except for
provided starter code; AI-generated code and previously completed projects
are not permitted.

