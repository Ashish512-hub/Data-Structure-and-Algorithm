package demos;

import java.util.Arrays;

public class SelectionSort {

	public static void main(String[] args) {
		
		int arr[] = {43,65,67,87,54,23,35,86};
		int n = arr.length;
		
		for(int i=0; i<n; i++) {
			int minIndex=i;
			
			for(int j=i+1; j<n-1;j++) {
				if(arr[j]< arr[minIndex]) {
					int temp = arr[j];
					arr[j] = arr[minIndex];
					arr[minIndex]= temp;
				}
			}
		}
		System.out.println("The sorted arrays is :"+Arrays.toString(arr));

	}

}
