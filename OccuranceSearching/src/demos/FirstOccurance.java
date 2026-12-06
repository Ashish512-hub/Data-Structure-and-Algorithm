package demos;

import java.util.Arrays;

public class FirstOccurance {

	public static int findFirstOccurrence(int[] arr, int target) {
		int left = 0;
		int right = arr.length - 1;
		int result =0;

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

	public static void main(String[] args) {
		int[] arr = { 1, 3, 5, 5, 5, 5, 7, 123, 125 };
		int target = 5;
		
		System.out.println(Arrays.toString(arr));
		
		System.out.println();

		int index = findFirstOccurrence(arr, target);
		System.out.println("First occurrence of " + target + " is at index: " + index);

	}
}
