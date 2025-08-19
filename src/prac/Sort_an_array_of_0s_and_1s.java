package prac;

import java.util.Arrays;

public class Sort_an_array_of_0s_and_1s {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {1, 0, 1, 1, 0, 1, 0, 0};
		int temp;
		int left = 0;
		int right = a.length-1;
		
		while(left < right) {
			
			if(a[left] == 0) {
				left++;
			}else if(a[right] == 1) {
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
