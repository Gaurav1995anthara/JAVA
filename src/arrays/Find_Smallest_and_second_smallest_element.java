package arrays;

public class Find_Smallest_and_second_smallest_element {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a[] = {17, 11, 23, 64, 41, 88, 35};
		
		int first;
		int second;
		if(a[0] < a[1]) {
			
			first = a[0];
			second = a[1];
		}else {
			
			first = a[1];
			second = a[0];
		}
		
		for(int i=2;i<a.length;i++) {
			
			if(a[i] < first) {
				
				second = first;
				first= a[i];
			}else if(a[i] > first && a[i] < second) {
				
				second = a[i];
			}
		}
		
		System.out.println("first smallest ---  "   +    first);
		System.out.println("second smallest ---  "   +    second);
	}

}
