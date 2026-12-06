package demos;

public class Rotate90Degree {

	public static void main(String[] args) {

		int arr[][] = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int row = arr.length;
		int col = arr[0].length;
		System.out.println("Before the Trannposing........");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// For the transposing the logic

		for (int i = 0; i < row; i++) {
			for (int j = i + 1; j < col; j++) {
				int temp = arr[j][i];
				arr[j][i] = arr[i][j];
				arr[i][j] = temp;
			}
			System.out.println();
		}
		System.out.println("After the transposing........");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}

		// for the 90 degree rotation logic

		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col / 2; j++) {
				int temp = arr[i][col - 1 - j];
				arr[i][col - 1 - j] = arr[i][j];
				arr[i][j] = temp;
			}
			
		}
		System.out.println();
		System.out.println("After the 90 degree rotation..");
		for (int i = 0; i < row; i++) {
			for (int j = 0; j < col; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
