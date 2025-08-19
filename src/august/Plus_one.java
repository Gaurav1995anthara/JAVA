package august;

import java.util.Arrays;

public class Plus_one {

	public static int[] oneplus(int[] a) {
		
		int n = a.length;
		
		for(int i=n-1;i>=0;i--) {
			
			if(a[i]<9) {
				a[i]++;
				return a;
			}
			a[i] = 0;
		}
		
		int[] newnum = new int[n+1];
		newnum[0] = 1;
		return newnum;
		
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {9,9};
		System.out.println(Arrays.toString(oneplus(a)));
	}

}
