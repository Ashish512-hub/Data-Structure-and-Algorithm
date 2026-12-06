package demos;

import java.util.Arrays;

public class NewInsertionSort {

	public static void main(String[] args) {

		int arr[] = { 45, 34, 65, 87, 98, 12, 31, 54 };
		int n = arr.length;

		System.out.println("The given Array :" + Arrays.toString(arr));

		for (int i = 1; i < n; i++) {
			int place = arr[i];
			int position = i - 1;

			while (position >= 0 && arr[position] > place) {
				arr[position + 1] = arr[position];
				position--;
			}
			arr[position + 1] = place;
		}
		System.out.println("Sorted Arrays :" + Arrays.toString(arr));

	}

}
