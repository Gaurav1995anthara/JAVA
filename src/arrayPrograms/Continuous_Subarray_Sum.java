package arrayPrograms;

public class Continuous_Subarray_Sum {

	public static void findSubarrayWithSum(int[] array, int targetSum) {
        int currentSum = array[0];
        int start = 0;

        for (int i = 1; i <= array.length; i++) {
            // If currentSum exceeds the target sum, remove elements from the start
            while (currentSum > targetSum && start < i - 1) {
                currentSum -= array[start];
                start++;
            }

            // If currentSum equals the target sum, print the subarray
            if (currentSum == targetSum) {
                System.out.println("Continuous subarray with sum " + targetSum + " found:");
                for (int j = start; j < i; j++) {
                    System.out.print(array[j] + " ");
                }
                System.out.println();
                return;
            }

            // Add the current element to currentSum
            if (i < array.length) {
                currentSum += array[i];
            }
        }

        System.out.println("No subarray found with sum " + targetSum);
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		  int[] array = {42, 15, 12, 8, 6, 32};
	        int targetSum = 26;

	        findSubarrayWithSum(array, targetSum);
	}

}
