package stringPrograms;

public class Reverse_Each_word {

	public static void reverse(String st) {
		
		String arr[] = st.split("\\s+");
		
		for(int i=0;i<arr.length;i++) {
			
			char c[] = arr[i].toCharArray();
			
			for(int j=c.length-1;j>=0;j--) {
				System.out.print(c[j]);
			}
			
			System.out.print(" ");
		}
		
		
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		Reverse_Each_word str = new Reverse_Each_word();
		str.reverse(st);
	}
	

}
