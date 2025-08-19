package arrayPrograms;

import java.util.Arrays;
import java.util.TreeSet;

public class Program_to_find_the_minimum_element_in_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {10, 20, 15, 2, 23, 90, 67};
		//method 1
		/*
		int min = a[0];
		
		for(int i=1;i<=a.length-1;i++) {
			
			if(a[i] < min) {
				min = a[i];
			}
		}
		
		System.out.println(min);
	}
	*/
		
	//method 2	
	TreeSet<Integer> tr = new TreeSet<Integer>(Arrays.asList(a));
	
	for(Integer i: tr) {
		System.out.println(i);
		break;
	}
	}
}
