package demos;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {

		int arr[] = { 34, 45, 65, 75, 12, 31, 23 };
		int n = arr.length;

		System.out.println("The Given Array :" + Arrays.toString(arr));

		boolean swapped = false;
		for (int i = 0; i < n - 1; i++) {
			swapped = false;

			for (int j = 0; j < n - i - 1; j++) {
				if (arr[j] > arr[j + 1]) {
					int temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println("The Sorted Array :" + Arrays.toString(arr));

	}

}
