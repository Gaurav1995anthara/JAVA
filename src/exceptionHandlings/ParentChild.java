package exceptionHandlings;
class Parents{
	

	int a = 10;
	int b=0;
	int c;
	int d;
	
	void aaa() {
		try {
		d = a + b;
		}catch(ArithmeticException e) {
			System.out.println(e);
			System.out.println(d);
		}
}
}

class Childs extends Parents{
	
	public void aaa() throws ArithmeticException{
		
		c = a/b;
	}
	
}
public class ParentChild {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Parents a = new Childs();
		a.aaa();
		
	}

}
