package Java_Coding;

public class PalindromeString {

	public static void main(String[] args) {

		int num = 121;
		int orig = num;
		int rev = 0;
		
		while(num > 0) {
			int dig = num % 10;
			rev = rev * 10 + dig;
			num = num/10;
			
		}
		if(orig == rev) {
			System.out.println("Palindrome");
		}
		
		else { 
			System.out.println("Not a Palindrome");
		}
	}

}
