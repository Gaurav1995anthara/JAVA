package stringPrograms;

public class Reverse_Each_word_using_StringBuffer {

	public static void reverse1(String st) {
		
		String word[] = st.split("\\s+");
		StringBuffer rev = new StringBuffer();
		for(String w: word) {
		StringBuffer buf = new StringBuffer(w);
		//buf.reverse();
		rev.append(buf.reverse()).append(" ");
		
		}
		
		System.out.println(rev);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String st = "gaurav is running";
		Reverse_Each_word_using_StringBuffer str = new Reverse_Each_word_using_StringBuffer();
		str.reverse1(st);
	}

}
