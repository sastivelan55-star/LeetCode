
import java.util.*;

class Solution {
    public String resultingString(String s) {

        Stack<Character> stack = new Stack<>();

        for (int i = 0; i < s.length(); i++) {

            char current = s.charAt(i);

            if (!stack.isEmpty()) {

                char previous = stack.peek();

                if (Math.abs(current - previous) == 1 ||
                    (current == 'a' && previous == 'z') ||
                    (current == 'z' && previous == 'a')) {

                    stack.pop();
                    continue;
                }
            }

            stack.push(current);
        }

        StringBuilder result = new StringBuilder();

        for (char ch : stack) {
    result.append(ch);
}

        return result.toString();
    }
}