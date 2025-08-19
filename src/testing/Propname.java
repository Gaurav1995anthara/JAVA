package testing;

public class Propname {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		String a = "propertiesFile->cell_manager_username";
		String b[] = a.split("->");
		String ans = "";
		if(b.length == 2) {
			ans = b[1];
			System.out.println(ans);
		}else if(b.length == 3) {
			ans = b[2];
			System.out.println(ans);
		}
	}

}
