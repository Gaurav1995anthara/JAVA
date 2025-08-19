package EveningPrograms;

import java.util.ArrayList;
import java.util.List;

public class Generate {

	public static List<String> generateParenthesis(int n) {

	    ArrayList<String> result = new ArrayList<String>();
	    //StringBuilder s = new StringBuilder();
	    generate(n, 0, 0, "", result);
	    return result;
	}
	public static void generate(int n, int left, int right, String s, ArrayList<String> result){

	    //left is num of '(' and right is num of ')'
	    if(left < right){
	        return;
	    }
	    if(left == n && right == n){
	        result.add(s);
	        return;
	    }
	    if(left == n){
	        //add ')' only.
	        generate(n, left, right + 1, s + ")", result);
	        return;
	    }
	    generate(n, left + 1, right, s + "(", result);
	    generate(n, left, right + 1, s + ")", result);
	    }
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int n = 3;
	        List<String> parentheses = generateParenthesis(n);
	        for (String s : parentheses) {
	            System.out.println(s);
	        }
	}

}
