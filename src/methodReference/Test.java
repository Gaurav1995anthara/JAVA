package methodReference;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//1 (static method) and return type should be same of FI
		Employee yee = Emp :: ref;
		
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("gaurav");
		
		System.out.println(yee.check(emp));
		
		
		
		//2 (Non static methos) and return type should be same of FI
		
		Emp g = new Emp();
		Employee yee1 = g :: ref1;
		
		Emp emp1 = new Emp();
		emp1.setId(1);
		emp1.setName("gaurav");
		System.out.println(yee1.check(emp1));
		
		
		
		// 3 NON static method but should not have any parameters and return type should be same of FI
		Employee yee2 = Emp :: ref2;
		
		Emp emp3 = new Emp();
		emp3.setId(1);
		emp3.setName("gaurav");
		emp3.setAge(20);
		System.out.println(yee2.check(emp3));
		
	}

}
