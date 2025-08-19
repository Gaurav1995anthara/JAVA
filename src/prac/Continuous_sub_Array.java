package prac;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Continuous_sub_Array {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] a = {15, 51, 7, 81, 5, 11, 25};
	     int targetsum = 41;
	     
	     ArrayList<Integer> arr = new ArrayList<Integer>();
	     
	     int currentsum = 0;
	     int startindex = 0;
	     
	     for(int endindex=0; endindex<a.length; endindex++) {
	    	 
	    	 currentsum = currentsum + a[endindex];
	    	 
	    	 
	     
	     
	     while(currentsum > targetsum) {
	    	 
	    	 currentsum = currentsum - a[startindex];
	    	 startindex++;
	     }
	     
	     if(currentsum == targetsum) {
	    	 
	    	 for(int i=startindex; i<=endindex; i++)
	    	 arr.add(a[i]);
	     } 
	    	 
	     }
	      
	        System.out.println(arr);
	}

}
