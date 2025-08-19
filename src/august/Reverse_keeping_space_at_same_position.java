package august;

public class Reverse_keeping_space_at_same_position {

	@SuppressWarnings("deprecation")
	public static String rev(String a) {
		char c[] = a.toCharArray();
		int start = 0;
		int end = a.length()-1;
		char temp;
		while(start<end) {
			if(!Character.isSpace(c[start]) && !Character.isSpace(c[end])) {	
				temp = c[start];
				c[start] = c[end];
				c[end] = temp;
				start++;
				end--;
			}else if(Character.isSpace(a.charAt(start))) {
				start++;;
			}else {
				end--;
			}
		}
		return String.valueOf(c);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "is a robot d";
		String ans =rev(a);
		System.out.println(ans);
	}

}
