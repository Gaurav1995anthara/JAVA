package strings;

import java.util.ArrayList;
import java.util.List;

public class GenerateParentheses {

	public static List<String> generateParentheses(int n) {
        List<String> result = new ArrayList<>();
        generateParenthesesHelper(result, "", 0, 0, n);
        return result;
    }

    private static void generateParenthesesHelper(List<String> result, String current, int open, int close, int max) {
        if (current.length() == max * 2) {
            result.add(current);
            return;
        }

        if (open < max) {
            generateParenthesesHelper(result, current + "(", open + 1, close, max);
        }
        if (close < open) {
            generateParenthesesHelper(result, current + ")", open, close + 1, max);
        }
        return;
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 2; // Example: generate parentheses for 3 pairs
        List<String> result = generateParentheses(n);
        System.out.println(result);
	}

}
