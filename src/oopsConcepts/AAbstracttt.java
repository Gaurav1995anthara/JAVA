package oopsConcepts;

abstract class Anjanai {
	
	public abstract void add();
	
	public abstract void sub();
	
	public void div() {
		System.out.println("AA - div");
	}
	
	public static void pj() {
		System.out.println("AA -- pj");
	}
}

class Pankaj extends Anjanai{

	@Override
	public void add() {
		System.out.println("ppp   - add");
		
	}

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		System.out.println("ppp -- subb");
	}
	
	
	
}

class JP extends Anjanai{

	@Override
	public void add() {
		
		
		System.out.println("jp -- add");
			
	}

	@Override
	public void sub() {
		// TODO Auto-generated method stub
		System.out.println("jp -- subb");
	}
	
}
public abstract class AAbstracttt {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		JP s = new JP();
		s.add();
		s.sub();
		
		
	}

}
