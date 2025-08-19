package j8_predicate;

import java.util.HashMap;
import java.util.function.Predicate;

public class J8_Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// takes one input and returns boolean
		// used in condition statements
		Employee em = new Employee();
		em.setId(100);
		em.setAge(2);
		em.setSalary(2000);
		
		Predicate<Employee> res = em1 -> em1.getSalary() >= 2000 && em1.getAge() > 1;
		
		if(res.test(em)) {
			System.out.println("come");
		}else {
			System.out.println("go");
		}
	}

}
