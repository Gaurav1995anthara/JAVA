package exceptionHandlings;

public class Throw_learn {

	int a = 10;
	int b = 0;
	int c;
	
	void Survey() {
		try {
		c = a/b;
		}catch(ArithmeticException e) {
			try {
			throw new CustomException("dont use 0 or 1 while dividing");
			
			}catch(CustomException e1) {
				System.out.println(e1);
			}
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Throw_learn v = new Throw_learn();
		
		v.Survey();
		
	}

}
