package arrayPrograms;

public class Find_the_Missing_Number_1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int[] arr = { 1,2,4,5,7,8,3 };
		int n = arr.length;
		int mathlen = arr.length+1;
		int sum1=((mathlen)*(mathlen+1))/2;
		System.out.println(sum1);
		int sum2 = 0;
        for(int i=0;i<n;i++)
          sum2= sum2 + arr[i];
        System.out.println(sum2);
        
        int result = sum1 - sum2;
        System.out.println(result);
	}

}
