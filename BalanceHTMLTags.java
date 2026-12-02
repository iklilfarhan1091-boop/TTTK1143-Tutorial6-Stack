import java.util.Scanner;
import java.util.Stack;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BalanceHTMLTags {
    private static final Pattern TAG_PATTERN = Pattern.compile("<\\s*(/?)\\s*(p|b|i|u)\\s*>", Pattern.CASE_INSENSITIVE);

    // Semak tag <p>, <b>, <i> dan <u> menggunakan stack.
    public static boolean areTagsBalanced(String html) {
        Stack<String> tags = new Stack<>();
        Matcher matcher = TAG_PATTERN.matcher(html);

        while (matcher.find()) {
            boolean isClosingTag = matcher.group(1).equals("/");
            String tagName = matcher.group(2).toLowerCase();

            if (!isClosingTag) {
                tags.push(tagName);
            } else {
                if (tags.isEmpty()) {
                    return false;
                }
                String openingTag = tags.pop();
                if (!openingTag.equals(tagName)) {
                    return false;
                }
            }
        }
        return tags.isEmpty();
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Baca satu baris HTML seperti format input dalam tutorial.
        String html = input.nextLine();

        System.out.println(areTagsBalanced(html) ? "Balance" : "Not balance");
        input.close();
    }
}
