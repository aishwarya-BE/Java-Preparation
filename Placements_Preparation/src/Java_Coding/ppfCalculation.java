package Java_Coding;

public class ppfCalculation {

	public static void main(String[] args) {
		
		double deposit = 20000;
		double rate = 7;
		double balance = 0;
		
		for(int i=1; i<=15; i++) {
			balance = (balance + deposit) * (1+rate / 100);
		}
		System.out.println("Total investment ===> "+(balance * 15));
		System.out.println("Maturity Amount ===> "+balance);
	}
}
