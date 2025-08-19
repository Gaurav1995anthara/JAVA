package arrays;

import java.util.Arrays;

public class Remove_Element {

	public static int remove(int[] a, int val) {
		
		int count = 0;
		
		for(int i=0;i<a.length;i++) {
			
			if(a[i] != val) {
				a[count] = a[i];
				count++;
			}
		}
		return count;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {3,2,2,3};
		int val = 3;
		int count = remove(a,val);
		System.out.println(count);
	}

}
