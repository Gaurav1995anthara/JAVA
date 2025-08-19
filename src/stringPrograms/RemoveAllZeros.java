package stringPrograms;

public class RemoveAllZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "gau0hdna000hsk0bc00123kp00";
		System.out.println(a.replaceAll("00", ""));
		char c[] = a.toCharArray();
		StringBuffer sb = new StringBuffer();
		for(int i=0;i<=c.length-1;i++) {
			
			
			if(c[i] == '0') {
				
				
				continue;
				
			}else {
				
				sb = sb.append(c[i]);
			}
		}
		
		System.out.println(sb);
	}

}
