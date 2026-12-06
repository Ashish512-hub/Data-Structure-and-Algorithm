package demos;

import java.util.Arrays;

public class SmallerElement {

	public static void main(String[] args) {

		int arr[] = { 4, 2, 1, 5, 3 };

		int answer[] = new int[arr.length];
		Arrays.fill(answer,	-1);
		for (int i = 0; i < arr.length; i++) {
			for (int j = i + 1; j < arr.length; j++) {
				if (arr[i] > arr[j]) {
					answer[i] = arr[j];
					break;
				}
			}
		}
		System.out.println("Answer " + Arrays.toString(answer));

	}

}
