package stringPrograms;

public class Swap_without_third_varaibale {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "coding";
		String b = "ninja";
		a = a.concat(b);
		//codingNINJA
		b = a.substring(0,a.length()-b.length());
		System.out.println(b);
		a = a.substring(b.length());
		System.out.println(a);
		
	}

}
