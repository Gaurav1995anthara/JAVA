package oopsConcepts;

public class Static_Test {

	public static int c;
	int a = 10;
	int b = 20;
	int d = 30;
	public void add() {
		c = a + b;
	}
	
	public void sub() {
		
		c = d + 3;
		System.out.println(c);
	}
	
	public void pp() {
		
		if(c > 30) {
			System.out.println("do");
		}else {
			System.out.println("don't do");
		}
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Static_Test t = new Static_Test();
		t.add();
		t.sub();
		t.pp();
		
		Static_Test t1 = new Static_Test();
		t1.pp();
		
	}

}
