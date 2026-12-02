import java.util.Scanner;
import java.util.Stack;

public class UndoEditor {
    private final Stack<String> textStack;
    private final Stack<String> undoStack;

    public UndoEditor() {
        textStack = new Stack<String>();
        undoStack = new Stack<String>();
    }

    // Tambah satu perkataan ke dalam editor.
    public void addText(String word) {
        textStack.push(word);
    }

    // Buang perkataan terakhir dan simpan perkataan tersebut dalam undo history.
    public String undo() {
        if (textStack.isEmpty()) {
            return null;
        }
        String removedWord = textStack.pop();
        undoStack.push(removedWord);
        return removedWord;
    }

    // Paparkan perkataan yang telah dibuang mengikut turutan ia dibuang.
    public void displayUndoHistory() {
        System.out.println("Undo history:");
        if (undoStack.isEmpty()) {
            return;
        }

        StringBuilder history = new StringBuilder();
        for (int i = 0; i < undoStack.size(); i++) {
            if (history.length() > 0) {
                history.append(' ');
            }
            history.append(undoStack.get(i));
        }
        System.out.println(history.toString());
    }

    // Paparkan ayat akhir berdasarkan perkataan yang masih berada dalam textStack.
    public void displayFinalSentence() {
        System.out.println("Final sentence:");
        StringBuilder sentence = new StringBuilder();
        for (int i = 0; i < textStack.size(); i++) {
            if (sentence.length() > 0) {
                sentence.append(' ');
            }
            sentence.append(textStack.get(i));
        }
        System.out.println(sentence.toString());
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        UndoEditor editor = new UndoEditor();

        while (input.hasNextLine()) {
            String word = input.nextLine().trim();
            if (word.equalsIgnoreCase("EXIT")) {
                break;
            }

            if (word.equalsIgnoreCase("UNDO")) {
                if (editor.undo() == null) {
                    System.out.println("Nothing to undo.");
                }
            } else if (!word.isEmpty()) {
                editor.addText(word);
            }
        }

        editor.displayFinalSentence();
        editor.displayUndoHistory();
        input.close();
    }
}
