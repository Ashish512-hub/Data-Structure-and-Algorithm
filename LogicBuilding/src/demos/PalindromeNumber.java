package demos;

public class PalindromeNumber {

	public static void main(String[] args) {
		
		int num=123;
		
		if(isPalindrome(num)) {
			System.out.println("Palindrome Number");
		}
		else {
			System.out.println("Not Palindrome Number");
		}

	}
	
	public static boolean isPalindrome(int n) {
		if(n < 0) {
			return false;
		}
		int digit=0;
		int reversed = 0;
		int original = n;
		while(n > 0) {
			
			digit = n % 10;
			reversed = reversed*10 + digit;
			n = n/10;
		}
		return original==reversed;
		
	}
	

}
