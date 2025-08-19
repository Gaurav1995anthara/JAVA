package arrays;

public class Find_A_peak_element_which_is_not_smaller_than_its_neighbours {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = new int[] {10, 20, 15, 2, 23, 90, 67};    //output : 20 or 90
		//int a[] = new int[] {10, 20, 21, 23, 33, 90, 105};
		int len = a.length;
		boolean ans = false;
		for(int i=1;i<len-1;i++) {
			
			if(a[i-1] < a[i] && a[i+1] < a[i]) {
				System.out.println("The value of i --> "+ a[i] + " is greater than it's neighbour ");
				ans = true;
			}else {
				continue;
			}
		}
		
		if(ans == false) {
			System.out.println("There is no element greater than it's neighbour");
		}
		
		
		
		
		
	}

}
