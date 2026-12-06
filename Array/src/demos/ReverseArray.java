package demos;

public class ReverseArray {

	public static void main(String[] args) {
		int arr[] = new int[] { 1, 2, 3, 4, 5, 6 };
  
		System.out.println("Normal Array :");
		for(int i=0; i<arr.length;i++) 
			System.out.print(arr[i] +" ");
	
		int temp ;
		int i=0;
		int j=arr.length-1;
		while(i <=j)
		{
			temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;
			j--;
		}
		
		System.out.println( );
		System.out.println("\nReverse Array :");
		
		for(int x=0 ; x<arr.length;x++)
		System.out.print(arr[x] +" ");
		
	}

}
