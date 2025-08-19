package prac;

import java.util.Arrays;

public class Sort_an_array_of_0s_and_1s_and_2s {

	  public static void sortArray(int[] arr) {
	        int low = 0;
	        int high = arr.length - 1;
	        int mid = 0;

	        while (mid <= high) {
	            switch (arr[mid]) {
	                case 0:
	                    swap(arr, low, mid);
	                    low++;
	                    mid++;
	                    break;
	                case 1:
	                    mid++;
	                    break;
	                case 2:
	                    swap(arr, mid, high);
	                    high--;
	                    break;
	            }
	        }
	    }

	    public static void swap(int[] arr, int i, int j) {
	        int temp = arr[i];
	        arr[i] = arr[j];
	        arr[j] = temp;
	    }
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] arr = { 0, 1, 2, 1, 0, 2, 1, 2, 0 };
	        System.out.println("Original array: " + Arrays.toString(arr));

	        sortArray(arr);

	        System.out.println("Sorted array: " + Arrays.toString(arr));
		
		
	}

}
