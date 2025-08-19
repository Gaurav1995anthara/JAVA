package exceptionHandlings;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

public class UnChecked {

	int a = 10;
	int b = 20;
	int c;
	
	void str() throws FileNotFoundException {
		
		write();
		System.out.println("chuu");
	}
	void write() throws FileNotFoundException  {
		
		
		FileInputStream ip = new FileInputStream("c:\\abc.txt");
		
		c = a + b;
		System.out.println(c);
		
		
	}
	public static void main(String[] args)  {
		// TODO Auto-generated method stub

		UnChecked un = new UnChecked();
		try {
		un.write();
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}finally {
			System.out.println("goovinda");
		}
	}

}
