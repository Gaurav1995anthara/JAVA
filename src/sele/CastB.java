package sele;

public class CastB extends CastA{
	
	public void addB() {
		System.out.println("add B");
	}
	
	public void subB() {
		System.out.println("sub B");
	}
	
	@Override
	public void mul() {
		System.out.println("mul B");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		CastA a = new CastB();
		a.addA();
		a.subA();
		a.mul();
		
		CastB b = (CastB) a;
		b.addB();
		b.subB();
		b.mul();
		
		
		
		
	}

}
