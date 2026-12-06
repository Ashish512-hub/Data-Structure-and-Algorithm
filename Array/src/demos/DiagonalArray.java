package demos;

public class DiagonalArray {

	public static void main(String[] args) {

		int arr[][] = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int row = arr.length;
		
		int column = arr[0].length;

		for (int i = 0; i < row; i++) {
			System.out.println(arr[i][i]);
		}
		System.out.println("Column"+arr[0].length);
		System.out.println("Row"+arr.length);
	}

}
