package Java_Coding;

public class Armstrong {

	public static void main(String[] args) {

		int num = 143;
		int orig = num;
		int sum = 0;
		
		while(num > 0) {
			int dig = num% 10;
			sum = sum +(dig *dig *dig);
			num = num/10;
		}
		
		if(orig == sum) {
			System.out.println("Armstrong");
		}
		
		else {
			System.out.println("Not an Armstrong");
		}
	}
}
