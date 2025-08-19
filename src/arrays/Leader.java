package arrays;

import java.util.ArrayList;
import java.util.List;

public class Leader {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] a = {8, 23, 19, 21, 15, 6, 11};
	     
		 ArrayList<Integer> arr1 = new ArrayList<Integer>();
		 
		 int leader = a[a.length-1];
		 arr1.add(leader);
		 
		 for(int i=a.length-2;i>=0;i--) {
			 
			 if(a[i] > leader) {
				 
				 leader = a[i];
				 arr1.add(a[i]);
				 
			 }
		 }
		 
			
		 ArrayList<Integer> rev = new ArrayList<Integer>();
		 
		 for(int j=arr1.size()-1; j >=0;j--) {
			 
			 rev.add(arr1.get(j));
		 }
		 
		 
		 System.out.println(rev);
	}

}
