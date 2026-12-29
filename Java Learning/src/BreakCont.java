
public class BreakCont {
	public static void main(String[] args) {
		for(int i=1; i<=15; i++) {
			
			if(i==3) {
				continue;
			}
			
			if(i==6) {
				break;
			}
			
			System.out.println(i);
		}
	}
}
