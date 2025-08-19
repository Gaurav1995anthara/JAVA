package exceptionHandlings;

public class Thow_Ex {

	int a = 10;
	int b = 0;
	int c;
	
	public void add() {
		
		try {
		c = a/b;
		throw new ArithmeticException("divide by zero and one is not recommented");
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Thow_Ex x = new Thow_Ex();
		x.add();
	}

}
