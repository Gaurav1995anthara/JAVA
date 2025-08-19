package arrayPrograms;

public class Find_a_peak_element_which_is_not_smaller_than_its_neighbours {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {10, 20, 15, 2, 23, 90, 67};
		
		for(int i=1;i<a.length-1;i++) {
			
			if((a[i-1]) < a[i] && (a[i+1]) < a[i]) {
				System.out.println(a[i]);
			}
		}
	}

}
