package arrays;

import java.util.ArrayList;
import java.util.Arrays;

public class ArrayList_to_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ArrayList<Integer> it = new ArrayList<Integer>();
		it.add(10);
		it.add(20);
		it.add(30);
		it.add(40);
		
		 Integer[] newArray = it.toArray(new Integer[it.size()]);

	        System.out.println("\nArrayList converted back to array:");
	        System.out.println(Arrays.toString(newArray));
	}

}
