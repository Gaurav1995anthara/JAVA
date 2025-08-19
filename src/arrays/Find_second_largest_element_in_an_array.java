package arrays;

public class Find_second_largest_element_in_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {1, 2, 3, 6,4, 6, 3, 3, 2, 4};
		int firstlargest, secondlargest;
		
		if(a[0] > a[1]) {
			
		    firstlargest = a[0];
		    secondlargest = a[1];
		    
		 }else {
			 
			 firstlargest = a[1];
			 secondlargest = a[0];
			 
		 }
		
		
		for(int i=2;i<a.length;i++) {
			
			if(a[i] > firstlargest) {
				
				secondlargest = firstlargest;
				firstlargest = a[i];
			}else if(a[i] < firstlargest && a[i] > secondlargest) {
				
				secondlargest = a[i];
			}
			
		}
		
		System.out.println(secondlargest);
		
	}

}
