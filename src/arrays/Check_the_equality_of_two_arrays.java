package arrays;

import java.util.Arrays;

public class Check_the_equality_of_two_arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {3,6,8,1,9};
		int b[] = {3,6,8,1,9};
		
		if(Arrays.equals(a, b)) {
			System.out.println("equal");
		}else {
			System.out.println("not equal");
		}
	}

}
