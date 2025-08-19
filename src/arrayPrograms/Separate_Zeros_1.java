package arrayPrograms;

public class Separate_Zeros_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] array = {0, 3, 0, 2, 0, 4, 5, 0, 1};
		 int left = 0;
	        int right = array.length - 1;

	        while (left < right) {
	            // Move left pointer to the first non-zero element
	            while (left < right && array[left] != 0) {
	                left++;
	            }

	            // Move right pointer to the first zero element from the end
	            while (left < right && array[right] == 0) {
	                right--;
	            }

	            // Swap non-zero element at left pointer with zero element at right pointer
	            if (left < right) {
	                int temp = array[left];
	                array[left] = array[right];
	                array[right] = temp;
	                left++;
	                right--;
	            }
	        }
	        
	        System.out.println("Array after separating zeros:");
	        for (int num : array) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	}

}
