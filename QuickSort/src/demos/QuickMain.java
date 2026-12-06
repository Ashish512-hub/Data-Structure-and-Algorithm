package demos;

import java.util.Arrays;

public class QuickMain {

	public static void main(String[] args) {

		int arr[] = { 23, 43, 54, 65, 76, 87, 1, 3, 7, 9 };
		int n = arr.length;

		quickSort(arr, 0, n - 1);
		System.out.println(Arrays.toString(arr));

	}

	private static void quickSort(int[] arr, int low, int high) {

		if (low < high) {
			int index = findpartion(arr, low, high);
			quickSort(arr, low, index - 1);
			quickSort(arr, index + 1, high);
		}

	}

	private static int findpartion(int[] arr, int low, int high) {
		int pivot = arr[high];
		int frace = low - 1;

		for (int i = low; i < high; i++) {
			if (arr[i] < pivot) {
				frace = frace + 1;
				swap(arr, frace, i);
			}
		}
		swap(arr, frace + 1, high);
		return frace + 1;
	}

	private static void swap(int[] arr, int index1, int index2) {
		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;

	}

}
