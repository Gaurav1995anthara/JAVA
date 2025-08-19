package streams_realTimeExamples;

import java.util.ArrayList;

public class DataBase {
	
	public static ArrayList<Employee> DBList() {
		
		ArrayList<Employee> ey = new ArrayList<Employee>();
		ey.add(new Employee(1,"gv","tax",9000));
		ey.add(new Employee(1,"kn","nontax",1000));
		ey.add(new Employee(1,"ov","tax",8000));
		ey.add(new Employee(1,"pv","nontax",3000));
		return ey;
		
	}

}
