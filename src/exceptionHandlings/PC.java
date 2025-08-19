package exceptionHandlings;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

class Par{
	int a = 10;
	int b = 20;
	int c;
	void add() {
		System.out.println("nothong");
	}
}
class Chi extends Par{
	
		public void add()  {
		
		//	FileInputStream ip = new FileInputStream("C://gsbhs.txtx");
		System.out.println("nothong  asassdcd");
	}
		
		public void sub() throws FileNotFoundException {
			
			FileInputStream ip = new FileInputStream("C://gsbhs.txtx");
			System.out.println("nothong");
		}
}
public class PC {

	public static void main(String[] args) throws FileNotFoundException {
		// TODO Auto-generated method stub

		Par p = new Chi();
		p.add();
		
		Chi l = new Chi();
		l.sub();
	}

}
