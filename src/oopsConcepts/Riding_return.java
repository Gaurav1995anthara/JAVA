package oopsConcepts;

class Rid{
	
	int a = 10;
	int b = 20;
	public Number add() {
		int num = a + b;
		return num;
	}
}
class Rid1 extends Rid{
	
	double a = 20;
	double b = 30;
	public Double add() {
		double sum = a + b;
		return sum;
	}
}
public class Riding_return {
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Rid r = new Rid1();
		System.out.println(r.add());
	}

}
