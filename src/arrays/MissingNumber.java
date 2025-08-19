package arrays;

public class MissingNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		 int[] a = { 1, 2, 4, 6, 3, 7, 8};
		 int n = a.length+1;
		 int total = 0;
		 int sum = (n * (n+1))/2;
		 System.out.println("sum ----> " +sum);
		 for(int i=0;i<a.length;i++) {
			 
			 total = total + a[i];
			 
		 }
		 
		 System.out.println("total ----> " + total);
		 int finall = sum - total;
		 
		 System.out.println(finall);
	}

}
