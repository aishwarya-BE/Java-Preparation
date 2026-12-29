package Java_Coding;

public class EMICalculation {
	
	public static void main(String[] args) {
		double principal = 140000;
		double rate = 10;
		int years = 5;
		
		double monthlyRate = rate/(12 * 100);
		
		int months = years * 12;
		
		double emi = (principal * monthlyRate * 
					 Math.pow(1+ monthlyRate, months))/
				(Math.pow(1+ monthlyRate, months)-1);
		
		System.out.printf("EMI ===> %.2f", emi);
//		System.out.printf("EMI ===> %.2f", emi);
	}
} 
