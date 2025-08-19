package oopsConcepts;

class R1{
	
	
	public void add() {
		
		System.out.println("add - r1");
	}
	
	public static void sub() {
		
		System.out.println("sub-r1");
	}
	
	public void div() {
		System.out.println("div-r1");
	}
}

class R2 extends R1{
	
public void add() {
		
		System.out.println("add - r2");
	}
	
	public static void sub() {
		
		System.out.println("sub-r2");
	}
	
	public void mul() {
		
		System.out.println("mul-r2");
	}
}
public class Rididng {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		R1 r = new R2();
		r.add();
		r.div();
		r.sub();
		
		R2 b = new R2();
		b.add();
		b.mul();
		b.sub();
	}

}
