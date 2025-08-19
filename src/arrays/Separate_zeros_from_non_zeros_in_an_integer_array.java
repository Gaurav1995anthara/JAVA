package arrays;

public class Separate_zeros_from_non_zeros_in_an_integer_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {12, 0, 7, 0, 8, 0, 3};
		
		int left = 0;
		int right = a.length-1;
		
		while(left <= right) {
			
			if(a[left]!=0) {
				left++;
			}else if(a[right] == 0) {
				right--;
			}else {
				int temp = a[left];
				 a[left] = a[right];
	                a[right] = temp;
	                left++;
	                right--;
			}
		}
		
		for (int num : a) {
            System.out.print(num + " ");
        }
        
		
	}

}
