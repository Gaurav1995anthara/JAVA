package arrays;

import java.util.Arrays;

public class Find_the_minimum_and_maximum_element_of_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		/*
		Arrays.sort(a);
		System.out.println("The smallest element is " + a[0]);
		System.out.println("The largest element is " + a[a.length-1]);
		*/
		int a[]={4,423,6,46,34,23,2,13,53,1};
		int min = a[0],max = a[0];
		
		
		for(int i=1;i<a.length;i++) {
			
			if(a[i] < min) {
				
				min = a[i];
			}
			
			if(a[i] > max) {
				max = a[i];
			}
		}
		
		System.out.println("the minimun element is " + min);
		System.out.println("the maximun element is " + max);
	}

}
