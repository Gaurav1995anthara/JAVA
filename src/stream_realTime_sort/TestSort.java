package stream_realTime_sort;

import java.util.ArrayList;
import java.util.Comparator;

import streams_realTimeExamples.DataBase;

public class TestSort {

	public void wesort() {
		
		ArrayList<streams_realTimeExamples.Employee> emp1 = DataBase.DBList();
		
		emp1.stream().sorted(Comparator.comparing(emp->emp.getSalary())).forEach(i->System.out.println(i));
		
	//	emp1.stream().sorted(Comparator.comparing(Employee::getName)).forEach(i->System.out.println(i));
		
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		TestSort t = new TestSort();
		t.wesort();
		
	}

}
