package EveningPrograms;

import java.util.ArrayList;
import java.util.List;

public class Generate_Patterns {

	    public static List<String> generateParenthesi(int n) {
	        List<String> result = new ArrayList<>();
	        backtrac(result, "", 0, 0, n);
	        return result;
	    }

	    private static void backtrac(List<String> result, String current, int open, int close, int max) {
	        if (current.length() == max * 2) {
	            result.add(current);
	          //  return;
	        }

	        if (open < max)
	            backtrac(result, current + "(", open + 1, close, max);
	        if (close < open)
	            backtrac(result, current + ")", open, close + 1, max);
	      //  return;
	    }

	    
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int n = 3;
	        List<String> parentheses = generateParenthesi(n);
	        for (String s : parentheses) {
	            System.out.println(s);
	        }
	}

}
