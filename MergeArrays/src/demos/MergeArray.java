package demos;

import java.util.Arrays;

public class MergeArray {

	public static void main(String[] args) {
		int arr1[] = { 1, 3, 5 };
		int arr2[] = { 2, 4, 6 };

		int mergeArray[] = new int[arr1.length + arr2.length];

		int i = 0;
		int j = 0;
		int k = 0;

		while (i < arr1.length && j < arr2.length) {
			if (arr1[i] < arr2[j]) {
				mergeArray[k++] = arr1[i++];
			} else {
				mergeArray[k++] = arr2[j++];
			}
		}

		while (i < arr1.length) {
			mergeArray[k++] = arr1[i++];
		}

		while (j < arr2.length) {
			mergeArray[k++] = arr2[j++];
		}

		System.out.println("The Sorted Arrays :" + Arrays.toString(mergeArray));
	}

}
