package demos;

import java.util.Arrays;

public class Bubble {

	public static void main(String[] args) {

		int arr[] = { 6, 2, 3, 1, 4, 5 };
		int n = arr.length;

		System.out.println("Given Array :" + Arrays.toString(arr));

		boolean swapped = false;
		for (int i = 0; i < n - 1; i++) {

			swapped = false;
			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
					swapped = true;
				}
			}

			if (!swapped) {
				break;
			}

		}
		System.out.println();
		System.out.println("Array is Swapped :" + Arrays.toString(arr));
	}

}
