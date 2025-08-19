package arrayPrograms;

public class Second_largest_element_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {985, 521, 975, 831, 985, 861};
		
		 int largest = Integer.MIN_VALUE;
	        int secondLargest = Integer.MIN_VALUE;

	        for (int num : a) {
	            if (num > largest) {
	                secondLargest = largest;
	                largest = num;
	            } else if (num > secondLargest && num < largest) {
	                secondLargest = num;
	            }
	        }

	        if (secondLargest != Integer.MIN_VALUE) {
	            System.out.println("The second largest element is: " + secondLargest);
	        } else {
	            System.out.println("There is no second largest element.");
	        }
		
	}

}
