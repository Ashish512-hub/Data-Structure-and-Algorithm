package demos;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {

		int arr[] = { 43, 56, 76, 87, 12, 34, 8, 3, 1 };
		int n = arr.length;
		System.out.println("The Given Arrays :" + Arrays.toString(arr));

		quickSort(arr, 0, n - 1);
		System.out.println("Sorted Arrays :" + Arrays.toString(arr));

	}

	private static void quickSort(int[] arr, int low, int high) {
		if (low < high) {
			int index = findPartition(arr, low, high);

			quickSort(arr, low, index - 1);
			quickSort(arr, index + 1, high);
		}

	}

	private static int findPartition(int[] arr, int low, int high) {
		int pivot = arr[high];
		int fence = low - 1;

		for (int i = low; i < high; i++) {
			if (arr[i] < pivot) {
				fence = fence + 1;
				int temp = arr[fence];
				arr[fence] = arr[i];
				arr[i] = temp;
			}
		}
		int temp = arr[fence + 1];
		arr[fence + 1] = arr[high];
		arr[high] = temp;

		return fence + 1;
	}
}
