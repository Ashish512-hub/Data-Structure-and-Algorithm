package demos;

public class ArmstrongNumber {

	public static void main(String[] args) {
		
		int num = 123;
		
		if(isArmstrong(num)) {
			System.out.println("Armstrong Number");
		}
		else {
			System.out.println("Not Armstrong Number");
		}
		
	}
	
	public static boolean isArmstrong(int n) {
		if(n<=0) {
			return false;
		}
			int digit=0;
			int arm =n;
			int sum=0;
			
			while(n>0) {
				digit = n % 10;
				sum = sum + digit*digit*digit;
				n = n/10;
			}
			return sum == arm;
				
		}
}
