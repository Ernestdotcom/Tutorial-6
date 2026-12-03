import java.util.ArrayDeque;
import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StringBuilder htmlInput = new StringBuilder();

        // Read line(s) of HTML input
        if (sc.hasNextLine()) {
            htmlInput.append(sc.nextLine());
        }

        ArrayDeque<String> stack = new ArrayDeque<>();
        Pattern tagPattern = Pattern.compile("</?[a-zA-Z0-9]+>");
        Matcher matcher = tagPattern.matcher(htmlInput.toString());

        boolean isBalanced = true;

        while (matcher.find()) {
            String tag = matcher.group().toLowerCase();

            if (!tag.startsWith("</")) {
                // Opening tag: extract tag name (e.g., "<p>" -> "p")
                String tagName = tag.substring(1, tag.length() - 1);
                stack.push(tagName);
            } else {
                // Closing tag: extract tag name (e.g., "</p>" -> "p")
                String tagName = tag.substring(2, tag.length() - 1);
                if (stack.isEmpty() || !stack.pop().equals(tagName)) {
                    isBalanced = false;
                    break;
                }
            }
        }

        if (isBalanced && stack.isEmpty()) {
            System.out.println("Balance");
        } else {
            System.out.println("Not balance");
        }
    }
}