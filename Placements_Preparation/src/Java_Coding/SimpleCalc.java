package Java_Coding;

public class SimpleCalc {

	public static void main(String[] args) {

		double p = 70000;
		double r = 5;
		double t = 2;
		
		double si = (p * r * t)/100;
		System.out.println("SIMPLE INTEREST ==> "+si);
		System.out.println("Amount in Total ===> "+(p + si));
		
	}

}
