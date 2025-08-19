package arrays;

import java.util.Arrays;

public class Minimum_absolute_difference_between_any_two_elements {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {5, 8, 4, 2, 9, 0, 1};
		
		Arrays.sort(a);   // 0 1 2 4 5 8 9
		
		int min = Math.abs(a[1] - a[0]);
		int value1 = a[0];
		int value2 = a[1];
		
		for(int i=2;i<a.length;i++) {
			
			if(Math.abs(a[i] - a[i-1]) < min) {
				
				min = Math.abs(a[i] - a[i-1]);
				value1 = a[i-1];
				value2 = a[i];
			}
		}
		
		System.out.println("The pairs are "+ value1 + " and " + value2);
		System.out.println("the minimun difference is " + min);
	}

}
