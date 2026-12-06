package demos;

import java.util.Arrays;

public class TransverArray {

	public static void main(String[] args) {
		int arr[][] = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int row = arr.length;
		int column = arr[0].length;

		System.out.println("Before Transposing....");

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();

		}

		// For the Transposing logic

		for (int i = 0; i < row; i++) {
			for (int j = i + 1; j < column; j++) {
				int temp = arr[i][j];
				arr[i][j] = arr[j][i];
				arr[j][i] = temp;
			}
			System.out.println();
		}
		System.out.println("After the Transposing.....");

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// For the 90 Degree Rotation Logic

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column / 2; j++) {
				int temp = arr[i][column - 1 - j];
				arr[i][column - 1 - j] = arr[i][j];
				arr[i][j] = temp;
			}
		}
		System.out.println();
		System.out.println("After the 90 degree");

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < column; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
