package arrays;

import java.util.Arrays;

public class Zeros_and_nonZeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {12, 0, 7, 0, 8, 0, 3};
		
		int i = a.length;
		int left = 0;
		int right = i-1;
		
		
		while(left <= right) {
			if(a[left] == 0) {
				left++;
			}else if(a[right]!=0) {
				right--;
			}else {
				
				int temp = a[left];
				a[left] = a[right];
				a[right] = temp;
				left++;
				right--;
			}
		}
		
		System.out.println(Arrays.toString(a));
	}

}
