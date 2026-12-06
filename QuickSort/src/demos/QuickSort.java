package demos;

import java.util.Arrays;

public class QuickSort {

	public static void main(String[] args) {

		int arr[] = { 5, 6, 71, 3, 98, 65, 34, 22 };
		int n = arr.length;
		quickSort(arr, 0, n - 1);
		System.out.println(Arrays.toString(arr));

	}

	public static void quickSort(int[] arr, int low, int high) {
		if (low < high) {
			int index = findpartition(arr, low, high);
			quickSort(arr, low, index - 1);
			quickSort(arr, index + 1, high);
		}
	}

	private static int findpartition(int[] arr, int low, int high) {
		int pivot = arr[high];
		int fence = low - 1;
		for (int i = low; i < high; i++) {
			if (arr[i] < pivot) {
				fence = fence + 1;
				swap(arr, fence, i);
			}
		}
		swap(arr, fence + 1, high);

		return fence + 1;
	}

	private static void swap(int[] arr, int i) {
		// TODO Auto-generated method stub

	}

	private static void swap(int[] arr, int index1, int index2) {

		int temp = arr[index1];
		arr[index1] = arr[index2];
		arr[index2] = temp;

	}

}
