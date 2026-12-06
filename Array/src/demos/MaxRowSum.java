package demos;

public class MaxRowSum {

	public static void main(String[] args) {

		int arr[][] = new int[][] { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };

		int row = arr.length;
		int column = arr[0].length;
		int sum = 0;
		int max = 0;
		
		for (int i = 0; i < row; i++) {
			sum = 0;
			for (int j = 0; j < column; j++)
				sum = sum + arr[i][j];
			System.out.println("Sum of Each Row " + i + ": " + sum);

		}
		if (max < sum) {
			max = sum;
		}

		System.out.println("The Maximun Sum of the row is " + max);

	}

}
