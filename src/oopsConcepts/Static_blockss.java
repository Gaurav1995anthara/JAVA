package oopsConcepts;

public class Static_blockss {

	int a;
	static int b;
	
	static
	{
		a = 10;
		b = 20;
		int c = 30;
		static int d = 40;
		int p;
		static int q;
		System.out.println("staticccc");
		System.out.println(a);
		System.out.println(b);
	}
	
	{
		a = 10;
		b = 20;
		int c = 30;
		static int d = 40;
		int p;
		static int q;
		System.out.println("non staticccc");
		System.out.println(a);
		System.out.println(b);
	}
	
	Static_blockss()
	{
		a = 10;
		b = 20;
		int c = 30;
		static int d = 40;
		int p;
		static int q;
		System.out.println("con");
		System.out.println(a);
		System.out.println(b);
	}
	
	public void add() 
	{
	
		a = 10;
		b = 20;
		int c = 30;
		static int d = 40;
		int p;
		static int q;
		System.out.println("add");
		System.out.println(a);
		System.out.println(b);
	}
	
	public static void sub() 
	{
		a = 10;
		b = 20;
		int c = 30;
		static int d = 40;
		int p;
		static int q;
		System.out.println("static sub");
		System.out.println(a);
		System.out.println(b);
	}
	
	
	
	
	public static void main(String[] args) {
		
	}
}
