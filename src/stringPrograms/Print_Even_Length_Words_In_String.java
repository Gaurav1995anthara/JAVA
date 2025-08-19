package stringPrograms;

public class Print_Even_Length_Words_In_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav    varma is     running";
		String b[] = a.split("\\s+");
	
		for(String ans :b) {
			
			if(ans.length()%2 == 0) {
				
				System.out.println(ans + " ");
			}
		}
		
	}

}
