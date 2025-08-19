package stringPrograms;

public class Reverse_Position_of_words_StringBuffer {

	public static void rev(String st) {
		
		String str[] = st.split("\\s+");
		StringBuffer rev = new StringBuffer();
		
		for(int i=str.length-1;i>=0;i--) {
			StringBuffer sb = new StringBuffer(str[i]);
			rev.append(sb).append(" ");
			
		}
		
		System.out.println(rev);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		rev(st);
	}

}
