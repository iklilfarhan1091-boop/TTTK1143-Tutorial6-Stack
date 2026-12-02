import java.util.Scanner;
import java.util.Stack;

public class PostfixMachine {
    private static final String END_ERROR = "ERROR: no END OF STRING in the expression";

    // Kira ungkapan postfix menggunakan stack integer.
    public static int evaluatePostfix(String expression) {
        Stack<Integer> values = new Stack<>();
        String[] tokens = expression.trim().split("\\s+");

        for (String token : tokens) {
            if (token.isEmpty() || token.equals(";")) {
                continue;
            }

            if (token.matches("\\d{1,3}")) {
                values.push(Integer.parseInt(token));
            } else if (isOperator(token)) {
                if (values.size() < 2) {
                    throw new IllegalArgumentException("Not enough operands.");
                }

                int operand2 = values.pop(); // Nilai yang dipop dahulu ialah operand kanan.
                int operand1 = values.pop(); // Nilai kedua ialah operand kiri.
                int result;

                switch (token) {
                    case "+":
                        result = operand1 + operand2;
                        break;
                    case "-":
                        result = operand1 - operand2;
                        break;
                    case "*":
                        result = operand1 * operand2;
                        break;
                    case "/":
                        if (operand2 == 0) {
                            throw new ArithmeticException("Division by zero.");
                        }
                        result = operand1 / operand2;
                        break;
                    default:
                        throw new IllegalArgumentException("Invalid operator.");
                }
                values.push(result);
            } else {
                throw new IllegalArgumentException("Invalid token: " + token);
            }
        }

        if (values.size() != 1) {
            throw new IllegalArgumentException("Invalid postfix expression.");
        }
        return values.pop();
    }

    private static boolean isOperator(String token) {
        return token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/");
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter postfix expression (end with ;):");
        String expression = input.nextLine().trim();

        // Semak sama ada ungkapan berakhir dengan semicolon.
        if (!expression.endsWith(";")) {
            System.out.println(END_ERROR);
            return;
        }

        expression = expression.substring(0, expression.length() - 1).trim();
        try {
            System.out.println(evaluatePostfix(expression));
        } catch (ArithmeticException | IllegalArgumentException e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
}
