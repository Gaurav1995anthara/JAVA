package oopsConcepts;
class MAS
{
	
	MAS(int a){
		
		System.out.println("masss1");
	}
	
	void add() {
		System.out.println("MAS - add");
	}
	
}
class PH extends MAS{
	
	PH(){
		
		super(5);
		this.add();
		System.out.println("childdd");
		
	}
	
	
	void add() {
		
		System.out.println("PH - add");
	}
	
}
public class LALAL {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		MAS o = new PH();
		o.add();
	}

}
