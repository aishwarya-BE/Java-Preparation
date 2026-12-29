package Java_Coding;

public class CompoundInterest {

	public static void main(String[] args) {

		double p = 80000;
		double r = 5;
		double t =2;
		
		double amount = p* Math.pow(1+r/100, t);
		double ci = amount - p;
		
		System.out.println("Amount ===> "+amount);
		System.out.println("Compound Interest ===> "+ci);
	}

}
