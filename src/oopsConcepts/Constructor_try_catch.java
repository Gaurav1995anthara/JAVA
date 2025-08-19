package oopsConcepts;


class Resh{
	
	Resh(){
		
		System.out.println("kali");
	}
	
	public Resh(int a, int b) {
		this.addd();
		System.out.println("aaa");
	}
  public void addd() {
		
		System.out.println("RE - addd");
	}
  
}

class Unni extends Resh{
	
	Unni(){
		
		this(3, 6);
		//super(1,2);
		System.out.println("pandu");
		this.sub();
		
		System.out.println("unni");
	}
	
	Unni(int p, int q){
		
		
		
		System.out.println("pjjj");
		this.sub();
		
		
	}
	
	public void addd() {
		
		System.out.println("addd");
	}
	
	public void sub() {
		
		System.out.println("sub");
	}
}
  class Constructor_try_catch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Resh a = new Unni();
		
		
		
		
	}

}
