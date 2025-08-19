package streams_realTimeExamples;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

public class ResultTax {

	public static List<Employee> check(String input) {
		
		if(input.equalsIgnoreCase("tax")) {
		return DataBase.DBList().stream().filter(i->i.getSalary()>4000).collect(Collectors.toList());
		
		
		}else {
			return DataBase.DBList().stream().filter(i->i.getSalary()<4000).collect(Collectors.toList());
		}
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
			System.out.println(check("tax"));
	}

}
