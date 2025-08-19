package strings;

import java.util.Stack;

public class Score_of_Parentheses {

	public static int scoreOfParentheses(String s) {
        Stack<Integer> stack = new Stack<>();
        stack.push(0); // The initial score

        for (char c : s.toCharArray()) {
            if (c == '(') {
                stack.push(0);
            } else {
                int innerScore = stack.pop();
                int outerScore = stack.pop();
                int newScore = outerScore + Math.max(2 * innerScore, 1);
                stack.push(newScore);
            }
        }

        return stack.pop();
    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	//	String parentheses = "(()(()))"; // Example input
		String parentheses = "(()))()())";
        int score = scoreOfParentheses(parentheses);
        System.out.println("Score: " + score);
	}

}
