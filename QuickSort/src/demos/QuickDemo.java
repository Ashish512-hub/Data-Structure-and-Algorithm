package demos;

import java.util.Arrays;

public class QuickDemo {

	public static void main(String[] args) {

		int arr[] = { 6, 7, 1, 3, 9, 4, 2, 10 };
		int n = arr.length;

		quickSort1(arr, 0, n - 1);

		System.out.println(Arrays.toString(arr));

	}

	private static void quickSort1(int[] arr, int low, int high) {

		if (low < high) {
			int index = findPartition(arr, low, high);
			quickSort1(arr, low, index - 1);
			quickSort1(arr, index + 1, high);

		}

	}

	private static int findPartition(int[] arr, int low, int high) {
		int pivot = arr[high];
		int fence = low - 1;

		for (int j = low; j < high; j++) {
			if (arr[j] < pivot) {
				fence = fence + 1;
				swap(arr, fence, j);
			}
		}
		swap(arr, fence + 1, high);
		return fence + 1;
	}

	private static void swap(int[] arr, int index1, int index2) {

		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;
	}

}
