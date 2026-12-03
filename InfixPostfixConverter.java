import java.util.ArrayDeque;
import java.util.Scanner;

public class InfixPostfixConverter {
    private static int precedence(char op) {
        switch (op) {
            case '+':
            case '-':
                return 1;
            case '*':
            case '/':
                return 2;
            case '^':
                return 3;
            default:
                return -1;
        }
    }

    public static String infixToPostfix(String infix) {
        ArrayDeque<Character> stack = new ArrayDeque<>();
        StringBuilder output = new StringBuilder();
        int i = 0;

        while (i < infix.length()) {
            char ch = infix.charAt(i);

            if (Character.isWhitespace(ch)) {
                i++;
                continue;
            }

            // Handle multi-digit numbers or single-letter variables
            if (Character.isLetterOrDigit(ch)) {
                while (i < infix.length() && Character.isLetterOrDigit(infix.charAt(i))) {
                    output.append(infix.charAt(i));
                    i++;
                }
                output.append(' ');
                continue;
            } else if (ch == '(') {
                stack.push(ch);
            } else if (ch == ')') {
                while (!stack.isEmpty() && stack.peek() != '(') {
                    output.append(stack.pop()).append(' ');
                }
                if (!stack.isEmpty()) {
                    stack.pop(); // Discard '('
                }
            } else {
                // Operator
                while (!stack.isEmpty() && stack.peek() != '(' &&
                       precedence(stack.peek()) >= precedence(ch)) {
                    output.append(stack.pop()).append(' ');
                }
                stack.push(ch);
            }
            i++;
        }

        while (!stack.isEmpty()) {
            output.append(stack.pop()).append(' ');
        }

        return output.toString().trim();
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String expression = sc.nextLine();
        System.out.println(infixToPostfix(expression));
    }
}