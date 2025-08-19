package stringPrograms;

public class String_Rotation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "abcdef";
		String b = "dcbafe";
		String result = "";
		// abcdefabcdef
		//fedcbafedcba
		
		
		a = a.concat(a);
		if(a.contains(b)){
			System.out.println("rotaion");
		}else {
			System.out.println("not");
		}
		
		if(a.indexOf(b)!= -1) {
			
		}
	}

}
