import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class UndoEditor {
    private Stack<String> textStack;
    private Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<>();
        undoStack = new Stack<>();
    }

    public void addText(String word) {
        textStack.push(word);
    }

    public String undo() {
        if (textStack.isEmpty()) {
            System.out.println("Nothing to undo.");
            return null;
        }
        String removedWord = textStack.pop();
        undoStack.push(removedWord);
        return removedWord;
    }

    public void displayUndoHistory() {
        System.out.println("Undo history:");
        for (int i = 0; i < undoStack.size(); i++) {
            System.out.print(undoStack.get(i));
            if (i < undoStack.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        for (int i = 0; i < textStack.size(); i++) {
            System.out.print(textStack.get(i));
            if (i < textStack.size() - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (sc.hasNextLine()) {
            String input = sc.nextLine().trim();
            if (input.equals("EXIT")) {
                break;
            } else if (input.equalsIgnoreCase("UNDO")) {
                editor.undo();
            } else if (!input.isEmpty()) {
                editor.addText(input);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
    }
}