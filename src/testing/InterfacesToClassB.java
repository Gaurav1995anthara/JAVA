package testing;

public class InterfacesToClassB implements InterfacesA{
	
	@Override
	public void add() {
		
		System.out.println("add");
	}

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		System.out.println("sub");
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InterfacesA a = new InterfacesToClassB();
		a.add();
		a.sub();
		
	}

	
}
