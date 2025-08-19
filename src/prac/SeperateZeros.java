package prac;

import java.util.Arrays;

public class SeperateZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]	= { 0, 1, 0, 3, 12, 0, 5, 0, 7 };
		
		int left = 0;
		int right = a.length-1;
		int temp=0;
		while( left <= right) {
			
			if(a[left] == 0) {
				left++;
			}else if(a[right]!=0) {
				right--;
			}else {
				temp = a[left];
				a[left] = a[right];
				a[right] = temp;
				left++;
				right--;
			}
			
		}
		
		System.out.println(Arrays.toString(a));
				
	
	}

}
