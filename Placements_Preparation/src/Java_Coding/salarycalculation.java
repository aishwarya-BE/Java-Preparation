package Java_Coding;

public class salarycalculation {

	public static void main(String[] args) {

		double basicSalary = 40000;
		double HRA = basicSalary * 20/100;
		double DA = basicSalary * 10/100;
		double grossSalary = basicSalary + HRA + DA;
		double PF = basicSalary* 12/100;
		double netSalary = grossSalary - PF;
		
		
		System.out.println("BasicSalary ===> "+basicSalary);
		System.out.println("HRA ===> "+HRA);
		System.out.println("DA ===> "+DA);
		System.out.println("grossSalary ===> "+grossSalary);
		System.out.println("PF ===> "+PF);
		System.out.println("netSalary ===> "+netSalary);

		
	}

}
