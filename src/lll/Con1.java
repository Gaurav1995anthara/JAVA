package lll;
abstract class ABB{
	
	public ABB() {
		System.out.println("1");
	}
	
	public ABB(int a, int b) {
		System.out.println("22");
	}
	
	
	public abstract void add();
	
	public void sub() {
		System.out.println("subb");
	}
}

public class Con1 extends ABB{

	public Con1() {
		this(2,3);
		super.add();
		super();
		System.out.println("llll");
	}
	public Con1(int a, int b) {
		this.mul();
		System.out.println("kkkk");
	}
	
	public void add() {
		System.out.println("add");
	}
	
	public void sub() {
		System.out.println("subb");
	}
	
	public void mul() {
		System.out.println("nul");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ABB c = new Con1();
		c.add();
		c.sub();
	}
}
