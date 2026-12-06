package demos;

public class SumOfDigit {

    public static void main(String[] args) {
        int num = 132;
        System.out.println("The Sum of given number is " + isSumDigits(num)); 
    }

    public static long isSumDigits(long n) {
        
        if (n < 0) {
            return 0;
        }

        long sum = 0;

        while (n > 0) {
            long digit = n % 10;  
            sum = sum + digit;   
            n = n / 10;         
        }

        return sum; 
    }
}
