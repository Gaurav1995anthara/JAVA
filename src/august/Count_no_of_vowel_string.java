package august;

public class Count_no_of_vowel_string {

	public static int vowel(String a) {
		
		String b[] = a.split("\\s+");
		String reg = "[AEIOUaeiou]";
		int count =0;
		for(int i=0;i<b.length;i++) {
			
			if(reg.contains(String.valueOf(b[i].charAt(0)))) {
				
				if(reg.contains(String.valueOf(b[i].charAt(b[i].length()-1)))) {
					count++;
				}
				
			}		
		}
		return count;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "are army u";
		int ans = vowel(a);
		System.out.println(ans);
	}

}
