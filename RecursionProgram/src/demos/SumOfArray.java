package demos;

public class SumOfArray {
	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
		int index = arr.length - 1;

		int totalSum = sumarr(arr, index);
		System.out.println("The sum of Array: " + totalSum);
	}

	public  static int sumarr(int arr[], int size) {

		if (size < 0) {
			return 0;
		}

		return arr[size] + sumarr(arr, size - 1);
	}
}
