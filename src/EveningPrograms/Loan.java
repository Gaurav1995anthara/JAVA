package EveningPrograms;

public class Loan {

	public static void main(String[] args) {
		
		int total = 5000000;
		int intrest;
		int month;
		int res;
		int pay = 45000;
		int rem;
		for (int i=0;i<67;i++) {
			
			intrest = (total*9)/100;
			month = intrest/12;
			System.out.println("month" + i + "---->" + month);
			rem = pay - month;
			total = total - rem;
			
		}
		
		System.out.println(total);

	}

}
