package arrayPrograms;

public class Find_the_Missing_Number {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1,2,4,5,7,8,3 };
		int n = arr.length;
		int temp[] = new int[n+1];
		
		for(int i=0;i<=n;i++) {
			temp[i] = 0;
		}
		
		for(int i=0;i<n;i++) {
			temp[arr[i]-1] = 1;
		}
		
		int sum=0;
		for(int i=0;i<=n;i++) {
			if(temp[i] ==0) {
				sum = i + 1;
			}
		}
		
		System.out.println(sum); 
	
	}

}
