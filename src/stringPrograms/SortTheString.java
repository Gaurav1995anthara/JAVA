package stringPrograms;

public class SortTheString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gauravbkc";
		char c[] = a.toCharArray();
		char temp;
		for(int i=0;i<c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				
				if(c[i] > c[j]) {
					
					temp = c[i];
					c[i] = c[j];
					c[j] = temp;
				}
			}
		}
		
		System.out.println(String.valueOf(c));
	
	}

}
