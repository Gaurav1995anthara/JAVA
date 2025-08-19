package arrays;

import java.util.Arrays;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[]={4,423,6,46,34,23,2,13,53,1};
		int temp=0;
		for(int i=0;i<a.length/2;i++) {
			
			temp = a[i];
			a[i] = a[a.length-i-1];
			a[a.length-i-1] = temp;
		}
		
		System.out.println(Arrays.toString(a));
	}

}
