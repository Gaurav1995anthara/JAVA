package testing;

public class SplitString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String a = "gaurav is running 'with' data device";
		String b[] = a.split("'");
		
		for(String ans : b) {
			if(ans.equalsIgnoreCase("with")) {
			System.out.println(ans);
			}
		}

	}

}
