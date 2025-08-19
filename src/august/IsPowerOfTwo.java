package august;

public class IsPowerOfTwo {

	public static boolean power(int n) {
		
		if(n == 0) {
			return false;
		}
		
		while(n!=1) {
			
			if(n%2!=0) {
				return false;
			}else {
				n = n/2;
			}
		}
		return true;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int n = 16;
		boolean ans = power(n);
		System.out.println(ans);
	}

}
