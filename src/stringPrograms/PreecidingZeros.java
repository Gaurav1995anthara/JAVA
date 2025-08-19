package stringPrograms;

public class PreecidingZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau0hdna000hsk0bc00123kp00";
		char c[] = a.toCharArray();
		StringBuffer sb = new StringBuffer();
		for(int i=0; i<c.length-1;i++) {
			
			if(c[i] == '0' && c[i+1] == '0') {
				
			continue;
			
			}else {
				sb.append(c[i]);
				
			}
		}
		
		System.out.println(sb.toString());
		
	}

}
