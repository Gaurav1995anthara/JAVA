package august;

import java.util.Arrays;

public class Array_Rotate {

	public static int[] rotate(int nums[], int k) {
		
		int n = nums.length;
		reverse(nums,0,n-1);
		
		// rotate right
		reverse(nums,0,k-1);
		reverse(nums,k,n-1);
		
		// rotate left
	//	reverse(nums,0,k);
	//	reverse(nums,k+1,n-1);
		return nums;
	}
	
	public static void reverse(int nums[], int start, int end) {
		
		while(start<=end) {
			int temp = nums[start];
			nums[start] = nums[end];
			nums[end] = temp;
			start++;
			end--;
		}
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int nums[] = {1,2,3,4,5,6,7};
		int k = 3;
		System.out.println(Arrays.toString(rotate(nums,k)));
		
		// 7 6 5 4 3 2 1
	}

}
