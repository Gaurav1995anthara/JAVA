package testing;

public class ClasB implements InterA{
	
	@Override
	public void add() {
		System.out.println("add");
		
	}

	@Override
	public void sub() {
		System.out.println("sub");
		
	}

	@Override
	public void mul() {
		System.out.println("div");
		
	}
	
	public void div() {
		System.out.println("div");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		InterA b = new ClasB();
		b.div();
	}

	

	
	
	
}
