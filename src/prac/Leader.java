package prac;

import java.util.ArrayList;

public class Leader {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a[] = {21, 58, 44, 14, 51, 36, 23};
		int leader = a[a.length-1];
		
		ArrayList<Integer> ar = new ArrayList<Integer>();
		
		for(int i=a.length-2;i>=0;i--) {
			
			if(a[i] > leader) {
				leader = a[i];
				ar.add(a[i]);
			}
		}
		
		 Integer[] newArray = ar.toArray(new Integer[ar.size()]);
		 
		 for(int i=newArray.length-1;i>=0;i--) {
			 System.out.println(newArray[i]);
		 }
		
	}

}
