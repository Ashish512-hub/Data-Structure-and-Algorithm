package demos;

public class RecursionUsingFactorial {

	public static void main(String[] args) {

		int n = 5;

		int factorialrec = factorialrec(n);
		System.out.println("The Factorial of :" + factorialrec);
	}

	public static int factorialrec(int n) {

		if (n == 0 || n == 1) {
			return n;
		}

		return n * factorialrec(n - 1);
	}

}
