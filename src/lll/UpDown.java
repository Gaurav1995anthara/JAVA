package lll;
class PK{
	
	public  void add() {
		System.out.println("aa");
	}
}
public class UpDown extends PK{

	public void mul() {
		System.out.println("mul");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		PK up = new UpDown();
		up.add();
		
		UpDown down = (UpDown)up ;
		down.mul();
		
	}

}
