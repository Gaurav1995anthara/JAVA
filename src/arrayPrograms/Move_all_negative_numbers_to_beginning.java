package arrayPrograms;

import java.util.Arrays;

public class Move_all_negative_numbers_to_beginning {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] a = { -1, 2, -3, 4, 5, 6, -7, 8, 9 };
		int right =0;
		int left = a.length-1;
		
		while(right <= left) {
			
			if(a[right] < 0) {
				right++;
			}else if(a[left] >=0) {
				left--;
			}else {
				int temp = a[left];
				a[left] = a[right];
				a[right] = temp;
			}
		}
		
		System.out.println(Arrays.toString(a));
	}

}
