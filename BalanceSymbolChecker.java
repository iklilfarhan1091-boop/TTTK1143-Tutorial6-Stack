import java.util.Scanner;
import java.util.Stack;

public class BalanceSymbolChecker {
    private static final String END_ERROR = "ERROR: no END OF STRING in the expression";

    // Semak padanan (), [] dan {} mengikut susunan yang betul.
    public static boolean isBalanced(String expression) {
        Stack<Character> symbols = new Stack<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '(' || ch == '[' || ch == '{') {
                symbols.push(ch);
            } else if (ch == ')' || ch == ']' || ch == '}') {
                if (symbols.isEmpty()) {
                    return false;
                }
                char opening = symbols.pop();
                if (!isMatchingPair(opening, ch)) {
                    return false;
                }
            }
            // Aksara lain seperti huruf, nombor dan operator diabaikan.
        }
        return symbols.isEmpty();
    }

    private static boolean isMatchingPair(char opening, char closing) {
        return (opening == '(' && closing == ')')
                || (opening == '[' && closing == ']')
                || (opening == '{' && closing == '}');
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter expression (end with ;):");
        String expression = input.nextLine();

        if (!expression.trim().endsWith(";")) {
            System.out.println(END_ERROR);
            return;
        }

        expression = expression.substring(0, expression.lastIndexOf(';'));
        System.out.println(isBalanced(expression) ? "Balance" : "Unbalance");
    }
}
