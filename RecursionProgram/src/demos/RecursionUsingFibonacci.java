package demos;

public class RecursionUsingFibonacci {

	public static void main(String[] args) {

		int n = 10;

		int fib = fib(n);

		System.out.println("The Fibonacci number is :" + fib(n));

	}

	public static int fib(int n) {

		if (n == 0 || n == 1) {
			return n;
		}

		return fib(n - 1) + fib(n - 2);

	}

}
