package demos;

import java.util.Scanner;

public class PerfectNumber {
	
	
	public static boolean isPerfect(int n) {
		int sum=0;
		for(int i=1; i<=n/2; i++) {
			if(n%i==0) {
				sum = sum + i;
			}
			
		}
		return sum ==n;
	}
  public static void main(String[] args) {
	  
	  System.out.println("Enter any number ");
	Scanner sc = new Scanner(System.in) ;
	int n=sc.nextInt();
	
	
	if(isPerfect(n)) {
		System.out.println("PerfectNumber");
	}else {
		System.out.println("Not Perfect Number");
	}
}
}