package august;

public class Reverse_words_in_string {

	public static String reverseWord(String a) {
		
		String b[] = a.trim().split("\\s+");
		StringBuilder result = new StringBuilder();
		for(int i=b.length-1;i>=0;i--) {
			
			result.append(b[i] + ' ');
			
		}
		
		// convert StringBuilder to String using "toString()"
		return result.toString().trim();
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "  the     sky is   blue   ";
		String ans = reverseWord(a);
		System.out.println(ans);
	}

}
