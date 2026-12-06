package demos;

import java.util.Arrays;

public class Binary {

	public static int binarySearch(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (arr[mid] == target) {
				return mid;
			}

			if (arr[mid] > target) {
				right = mid - 1;
			} else {
				left = mid + 1;

			}
		}
		return -1;
	}

	public static void main(String[] args) {

		int arr[] = { 1, 3, 5, 7, 9, 11, 16, 17, 18, 31 };
		int target = 31;

		System.out.println(Arrays.toString(arr));

		int index = binarySearch(arr, target);
		System.out.println("The Element present in " + index);
	}

}
