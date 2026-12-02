import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.Stack;

public class InfixPostfixConverter {

    // Tukar ungkapan infix kepada postfix (Reverse Polish Notation).
    public static String convertToPostfix(String expression) {
        List<String> output = new ArrayList<>();
        Stack<String> operators = new Stack<>();
        List<String> tokens = tokenize(expression);

        for (String token : tokens) {
            if (isOperand(token)) {
                output.add(token);
            } else if (token.equals("(")) {
                operators.push(token);
            } else if (token.equals(")")) {
                while (!operators.isEmpty() && !operators.peek().equals("(")) {
                    output.add(operators.pop());
                }
                if (operators.isEmpty()) {
                    throw new IllegalArgumentException("Mismatched parentheses.");
                }
                operators.pop(); // Buang kurungan buka.
            } else if (isOperator(token)) {
                while (!operators.isEmpty()
                        && isOperator(operators.peek())
                        && precedence(operators.peek()) >= precedence(token)) {
                    output.add(operators.pop());
                }
                operators.push(token);
            } else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        while (!operators.isEmpty()) {
            String operator = operators.pop();
            if (operator.equals("(") || operator.equals(")")) {
                throw new IllegalArgumentException("Mismatched parentheses.");
            }
            output.add(operator);
        }

        if (output.isEmpty()) {
            throw new IllegalArgumentException("Expression is empty.");
        }
        return String.join(" ", output);
    }

    // Pecahkan nombor, nama pemboleh ubah, operator dan kurungan.
    private static List<String> tokenize(String expression) {
        List<String> tokens = new ArrayList<>();
        int index = 0;

        while (index < expression.length()) {
            char current = expression.charAt(index);

            if (Character.isWhitespace(current)) {
                index++;
            } else if (Character.isDigit(current)) {
                int start = index;
                while (index < expression.length() && Character.isDigit(expression.charAt(index))) {
                    index++;
                }
                tokens.add(expression.substring(start, index));
            } else if (Character.isLetter(current) || current == '_') {
                int start = index;
                while (index < expression.length()) {
                    char ch = expression.charAt(index);
                    if (!Character.isLetterOrDigit(ch) && ch != '_') {
                        break;
                    }
                    index++;
                }
                tokens.add(expression.substring(start, index));
            } else if ("+-*/()".indexOf(current) >= 0) {
                tokens.add(String.valueOf(current));
                index++;
            } else {
                throw new IllegalArgumentException("Invalid character: " + current);
            }
        }
        return tokens;
    }

    private static boolean isOperand(String token) {
        return token.matches("[A-Za-z_][A-Za-z0-9_]*") || token.matches("\\d+");
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    private static int precedence(String operator) {
        if (operator.equals("*") || operator.equals("/")) {
            return 2;
        }
        if (operator.equals("+") || operator.equals("-")) {
            return 1;
        }
        return 0;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter infix expression: ");
        String expression = input.nextLine();

        try {
            System.out.println(convertToPostfix(expression));
        } catch (IllegalArgumentException e) {
            System.out.println("Invalid expression: " + e.getMessage());
        }
    }
}
