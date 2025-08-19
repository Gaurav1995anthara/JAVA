package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayToArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 Integer[] a = { 1, 2, 4, 6, 3, 7, 8};
		 
		 ArrayList<Integer> itr = new ArrayList<Integer>(Arrays.asList(a));
		 
		 System.out.println(itr);
	}

}
