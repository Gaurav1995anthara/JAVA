package prac;

public class Find_contiguous_sub_array_with_maximum_sum {

	static int total = 0;
	public static int[] findMaxSumSubarray(int[] arr) {
        int maxSum = Integer.MIN_VALUE;
        int currentSum = 0;
        int start = 0;
        int end = 0;
        int tempStart = 0;
       
        for (int i = 0; i < arr.length; i++) {
            currentSum += arr[i];

            if (currentSum > maxSum) {
                maxSum = currentSum;
                start = tempStart;
                end = i;
            }

            if (currentSum < 0) {
                currentSum = 0;
                tempStart = i + 1;
            }
        }

        // Create the result subarray
        int[] result = new int[end - start + 1];
        System.arraycopy(arr, start, result, 0, end - start + 1);
        return result;
    }

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = {2, -3, 7, -4, 2, 5, -8, 6, -1};
        int[] maxSumSubarray = findMaxSumSubarray(arr);
        //int total = 0;
        System.out.println("Maximum Sum Subarray:");
        for (int num : maxSumSubarray) {
        	total += num;
            System.out.print(num + " ");
        }
        System.out.println();
        System.out.println(total);
	}

}
