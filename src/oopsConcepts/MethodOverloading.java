package oopsConcepts;

public class MethodOverloading {

	public static void add(int a, String b) {
		System.out.println("one");
	}
	
	public void add(String b, int a) {
		
		System.out.println("two");
	}
	

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MethodOverloading v = new MethodOverloading();
		v.add(1, "jia");
		v.add("pia", 2);
		
	}

}
