package stringPrograms;

public class CountVowels {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gaurav varma is running";
		String vowels = "[aeiouAEIOU]";
		char c[] = a.toCharArray();
		int count=0;
		
		for(int i=0;i<c.length;i++) {
			if(vowels.contains(String.valueOf(c[i]))) {
				count++;
			}
		}
		
		System.out.println(count);
	}

}
