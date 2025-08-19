package arrayPrograms;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Separate_Zeros {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] array = {0, 3, 0, 2, 0, 4, 5, 0, 1};

	        List<Integer> zeros = new ArrayList<>();
	        List<Integer> nonZeros = new ArrayList<>();

	        // Separate zeros and non-zeros
	        for (int num : array) {
	            if (num == 0) {
	                zeros.add(num);
	            } else {
	                nonZeros.add(num);
	            }
	        }

	        // Combine zeros and non-zeros
	        List<Integer> separatedArray = new ArrayList<>();
	        separatedArray.addAll(nonZeros);
	        separatedArray.addAll(zeros);

	      //  System.out.println(separatedArray);
	        // Convert separated array back to integer array
	        int[] separatedIntArray = separatedArray.stream().mapToInt(i->i).toArray();
	      
	        // Print the separated array
	        System.out.println("Array after separating zeros:");
	        for (int num : separatedIntArray) {
	            System.out.print(num + " ");
	        }
	        System.out.println();
	}

}
