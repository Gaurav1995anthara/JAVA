package arrayPrograms;

import java.util.Arrays;

public class Reverse_an_array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Integer a[] = {10, 20, 15, 2, 23, 90, 67};
		int temp=0;
		
		for(int i=0;i<a.length/2;i++) {
			temp = a[i];
			a[i] = a[a.length-i-1];
			a[a.length-i-1] = temp;
		}
		
		System.out.println(Arrays.toString(a));
		
		
	}

}
