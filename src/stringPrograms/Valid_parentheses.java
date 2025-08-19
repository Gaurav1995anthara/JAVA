package stringPrograms;

import java.util.Stack;

public class Valid_parentheses {
	
   	public static void main(String[] args) {
		// TODO Auto-generated method stub
   			
   		String a = "{[()]}";
   		char c[] = a.toCharArray();
   		
   		Stack<Character> st = new Stack<Character>();
   		
   		for(int i=0;i<c.length;i++) {
   			
   			if(c[i] == '{' || c[i] == '[' || c[i] == '(') {
   				st.push(c[i]);
   			}else if(c[i] == ')' && st.peek()== '(') {
   				st.pop();
   			}else if(c[i] == ']' && st.peek() == '[') {
   				st.pop();
   			}else if(c[i] == '}' && st.peek() == '{') {
   				st.pop();
   			}else {
   				
   				break;
   			}
   		}
   		
   		if(st.isEmpty()) {
   			System.out.println("valid");
   		}else {
   			System.out.println("Not Valid");
   		}
		
	    }

}
