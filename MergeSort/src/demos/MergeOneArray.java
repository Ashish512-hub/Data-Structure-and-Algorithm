package demos;

import java.util.Arrays;

public class MergeOneArray {
	public static void main(String[] args) {
		int arr[] = { 23, 65, 76, 10, 87, 98, 12 };
		int[] temp = new int[arr.length];

		mergeSort(arr, 0, arr.length - 1, temp);
		System.out.println(Arrays.toString(arr));
	}

	public static void mergeSort(int[] arr, int left, int right, int[] temp) {

		if (left < right) {
			int mid = left + (right - left) / 2;

			mergeSort(arr, left, mid, temp);
			mergeSort(arr, mid + 1, right, temp);
			mergeArray(arr, left, mid, right, temp);
		}
	}

	public static void mergeArray(int[] arr, int left, int mid, int right, int[] temp) {

		for (int i = left; i <= right; i++) {
			temp[i] = arr[i];
		}

		int i = left;
		int j = mid + 1;
		int k = left;

		while (i <= mid && j <= right) {
			if (temp[i] <= temp[j]) {
				arr[k++] = temp[i++];
			} else {
				arr[k++] = temp[j++];
			}
		}

		while (i <= mid) {
			arr[k++] = temp[i++];
		}

		while (j <= right) {
			arr[k++] = temp[j++];
		}

	}
}
