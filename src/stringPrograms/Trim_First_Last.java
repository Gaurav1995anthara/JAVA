package stringPrograms;

public class Trim_First_Last {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String s = "   hi   hello    ";
		char c[] = s.toCharArray();
		String ans = "";
		
		int first = 0;
		int last = 0;
		
		for(int i=0;i<=c.length;i++) {
			if(c[i] == ' ') {
				first = i;
				
			}else {
				break;
			}
		}
		for(int j=c.length-1;j>0;j--) {
			if(c[j] == ' ') {
				last = j;
				
			}else {
				break;
			}
		}
		
		ans = ans + s.substring(first+1, last);
		System.out.println(ans);
		
	}

}
