package demos;

import java.util.Arrays;

public class CountOccurance {

	public static int findFirstOccurrence(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		int result = -1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (arr[mid] == target) {
				result = mid;
				right = mid - 1;
			} else if (arr[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return result;
	}

	public static int findLastOccurrence(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		int result = -1;

		while (left <= right) {
			int mid = left + (right - left) / 2;

			if (arr[mid] == target) {
				result = mid;
				left = mid + 1;
			} else if (arr[mid] < target) {
				left = mid + 1;
			} else {
				right = mid - 1;
			}
		}
		return result;
	}

	public static void main(String[] args) {
		int[] arr = { 1, 2, 3, 4, 5, 5, 6, 6, 6, 6, 7, 9 };
		int target = 5;

		System.out.println("Array: " + Arrays.toString(arr));
		System.out.println("Target: " + target);
		System.out.println();

		int firstIndex = findFirstOccurrence(arr, target);
		int lastIndex = findLastOccurrence(arr, target);

		int count = 0;
		if (firstIndex != -1 && lastIndex != -1) {
			count = lastIndex - firstIndex + 1;
		}

		System.out.println("First occurrence of " + target + " is at index: " + firstIndex);
		System.out.println("Last occurrence of " + target + " is at index: " + lastIndex);
		System.out.println("Total Count is: " + count);
	}
}
