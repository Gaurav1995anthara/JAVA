package arrayPrograms;

import java.util.ArrayList;

public class Leaders_In_Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] array = {16, 17, 4, 3, 5, 2};
		 int temp;
		 ArrayList<Integer> it = new ArrayList<Integer>();
		 int n = array.length;
		 int maxFromRight = array[n-1];
		 
		 it.add(maxFromRight);
		 
		 for(int i=n-2;i>=0;i--) {
			 
			 if(array[i] > maxFromRight) {
				 
				 maxFromRight = array[i];
				 it.add(maxFromRight);
				 
			 }
		 }
		 
		 System.out.println(it);
	}

}
