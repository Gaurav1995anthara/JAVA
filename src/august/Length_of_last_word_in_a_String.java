package august;

public class Length_of_last_word_in_a_String {

	public static int lastWord(String a) {
		
		String b[] = a.split("\\s+");
		int len = b.length-1;
		return b[len].length();
		
	}
	
	public static int lastWordLen(String b) {
		
		String str = b.trim();
		int count = 0;
		
		for(int i = str.length()-1;i>=0;i--) {
			
			if(str.charAt(i)!=' ') {
				count++;
			}else {
				break;
			}
		}
		
		return count;
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		
		// output is "world" length is 5
		String a = "  hello  world  ";
		int ans = lastWord(a);
		System.out.println(ans);
		
		
		// second way
		String b[] = a.split("\\s+");
		int len = b.length-1;
		System.out.println(b[len] + "----->" + b[len].length());
		
		//third way
		int res = lastWordLen(a);
		System.out.println(res);
		
		
	}

}
