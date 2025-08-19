package exceptionHandlings;

public class Exceptions {

	int a = 10;
	int b=0;
	int c;
	int d;
	
	void aaa() {
		try {
		abs();
		}catch(ArithmeticException e) {
			System.out.println(e);
		}
		System.out.println("initial");
	}
	void abs() {
		
		cal();
		System.out.println("abs");
	}
	void cal() {
			c = a/b;
		}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Exceptions x = new Exceptions();
		x.aaa();
		
		
	}

}
