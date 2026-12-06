package demos;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		int arr[] = { 12, 34, 7, 45, 78, 9, 6, 1, 2 };

		int n = arr.length;

		System.out.println("The Given Array :" + Arrays.toString(arr));

		for (int i = 1; i < n; i++) {
			int place = arr[i];
			int position = i - 1;

			while (position >= 0 && arr[position] > place) {
				arr[position + 1] = arr[position];
				position--;
			}
			arr[position + 1] = place;
		}
		System.out.println("Sorted Arrays : " + Arrays.toString(arr));

	}

}
