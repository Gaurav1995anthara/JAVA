package java8;

public class CalculateMath {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	    
		Calculator cal = (a,b) -> {
			
			double c = a + b;
			return c;
		};
		
		double ans = cal.maths(2.909, 6.002);
		System.out.println(ans);
	}

}
