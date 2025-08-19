package arrayPrograms;

import java.util.Arrays;

public class Java_program_to_check_the_equality_of_two_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] a = {2, 7, 1, 7, 5};
         
	     int[] b = {2, 5, 1, 7, 7};
	     
	     if(a.length != b.length) {
	    	 System.out.println("Two Arrays are not equal");
	     }
	     
	     Arrays.sort(a);
	     Arrays.sort(b);
	     
	     boolean result = Arrays.equals(a, b);
	     
	     if(result == true) {
	    	 System.out.println("Two Arrays are equal");
	     }else {
	    	 System.out.println("Two Arrays are not equal");
	     }
	}

}
