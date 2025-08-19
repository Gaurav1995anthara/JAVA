package stringPrograms;

public class First_Letter_ToUpper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav vaRMA is RunninG";;
		String first = "";
		String last = "";
		String ans = "";
		
		String c[] = a.split("\\s+");
		
		for(int i=0;i<c.length;i++) {
			
			first =  c[i].substring(0, 1);
			last =  c[i].substring(1);
			ans = ans + first.toUpperCase() + last + " ";
		}
		
		System.out.println(ans);
	}

}
