package demos;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		int arr[] = {50,32,56,12,43,57,87,65};
		int n= arr.length;
		
		System.out.println("Given Array : " +Arrays.toString(arr));
		
		for(int i=0; i<n-1;i++)
		{
			int minIndex=i;
			for(int j=i+1; j<n ; j++)
			{
				if(arr[j]<arr[minIndex]) {
					minIndex =j;
				}
			}
			if(i!=minIndex)
			{
				int temp = arr[i];
				arr[i]= arr[minIndex];
				arr[minIndex] = temp;
			}
				
		}
		System.out.println();
		System.out.println("Sorted Array : "+Arrays.toString(arr));
	}

}
