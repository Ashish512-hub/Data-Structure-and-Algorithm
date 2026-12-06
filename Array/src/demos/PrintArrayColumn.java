package demos;

public class PrintArrayColumn {

	public static void main(String[] args) {
		
		int arr [] [] = new int [] [] {{1,2,3},{4,5,6},{7,8,9}};
		
		int row=arr.length;
		int column=arr[0].length;
		
		for(int j=0; j<column; j++)
		{
			for(int i=0; i<row; i++)
			{
				System.out.print(arr[i][j]+" ");
			}
			System.out.println();
		}

	}

}
