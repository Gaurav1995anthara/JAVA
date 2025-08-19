package oopsConcepts;

class Executee implements  Sud1,Sud2{

	@Override
	public void add() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		
	}
/*
	public void mul() {
		
		Sud2.super.mul();
		System.out.println("pppppppp");
	}
*/
	public static void div() {
		
		Sud2.div();
		System.out.println("didididiid");
	}
}

public class Interpp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Executee e = new Executee();
		e.add();
		e.sub();
		e.mul();
	}

}
