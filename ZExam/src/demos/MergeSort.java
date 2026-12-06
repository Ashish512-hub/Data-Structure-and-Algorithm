package demos;

import java.util.Arrays;

public class MergeSort {

	public static void main(String[] args) {
		int arr[] = { 65, 43, 23, 76, 87, 12, 9, 4, 1 };
		System.out.println("Given Arrays :" + Arrays.toString(arr));
		int n = arr.length;

		mergeSort(arr, 0, n - 1);
		System.out.println("Sorted Arrays :" + Arrays.toString(arr));
	}

	private static void mergeSort(int[] arr, int low, int high) {

		if (low < high) {
			int mid = low + (high - low) / 2;
			mergeSort(arr, low, mid);
			mergeSort(arr, mid + 1, high);

			mergeArray(arr, low, mid, high);
		}

	}

	private static void mergeArray(int[] arr, int low, int mid, int high) {

		int n1 = mid - low + 1;
		int n2 = high - mid;

		int arr1[] = new int[n1];
		int arr2[] = new int[n2];

		for (int i = 0; i < n1; i++) {
			arr1[i] = arr[low + i];
		}

		for (int j = 0; j < n2; j++) {
			arr2[j] = arr[mid + 1 + j];
		}
		int i = 0;
		int j = 0;
		int k = low;
		while (i < n1 && j < n2) {
			if (arr1[i] < arr2[j]) {
				arr[k++] = arr1[i++];
			} else {
				arr[k++] = arr2[j++];
			}
		}

		while (i < n1) {
			arr[k++] = arr1[i++];
		}
		while (j < n2) {
			arr[k++] = arr2[j++];
		}

	}

}
