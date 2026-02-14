import java.util.Stack;

/**
 * Leetcode problem: https://leetcode.com/problems/clear-digits/description/?envType=problem-list-v2&envId=stack
 */
public class ClearDigits {
    public String clearDigits(String s) {

       Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {
            char let = s.charAt(i);

            if (Character.isDigit(let) && !stack.isEmpty()) {
                stack.pop();
            } else {
                stack.push(let);
            }
        }

        StringBuilder result = new StringBuilder();

        for (char c : stack) {
            result.append(c);
        }

        return result.toString();
    }
}