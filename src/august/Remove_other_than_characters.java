package august;

public class Remove_other_than_characters {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "as_  sd:o@ hsi[ sn2 k??";
		
		//method 1
		char c[] = a.toCharArray();
		String res = "";
		for(int i=0;i<c.length;i++) {
		if(Character.isAlphabetic(c[i])) {
			
			res = res + c[i];
		}
	}
		
		System.out.println("method 1----> " + res);
		
		
		
		//method 2
		
		String reg = "[^A-Za-z]";
		a = a.replaceAll(reg, "");
		System.out.println(a);
		
	}

}
