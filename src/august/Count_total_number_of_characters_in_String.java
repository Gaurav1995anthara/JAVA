package august;

public class Count_total_number_of_characters_in_String {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "  hello    java  ";
		a = a.trim().replaceAll("\\s+", "");
		System.out.println(a.length());
		
		
	}

}
