package stringPrograms;

public class Panagram {

	public static void pana(String a) {
		
		a  = a.toLowerCase();
		
		boolean allLetterPresent = true;
		for(char ch = 'a';ch <= 'z'; ch++) {
			
			if(!a.contains(String.valueOf(ch))) {
				allLetterPresent = false;
				break;
			}
		}
		
		if(allLetterPresent) {
			System.out.println("panagram");
		}else {
			System.out.println("not");
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "12345Abcdefghijklmnopqrstuvwxyz12";
		 pana(a);
	}

}
