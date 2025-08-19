package oopsConcepts;

class Non1{
	
	public final void add() {
		
		System.out.println("Non1 - add");
	}
	
	public static final void sub() {
		System.out.println("Non1 - sub");
	}
}

class Non2 extends Non1{
	
	public static final void sub1() {
		System.out.println("Non2 - sub");
	}
}
public class Rididng_non_access_specifiers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Non1 v= new Non2();
		v.add();
		v.sub();
		
		
		
	}

}
