package demos;

import java.util.Arrays;

public class New {

	public static void main(String[] args) {
		
		int arr[] = {45,23,12,54,56,87,97,14,51};
		int n=arr.length;
		
		System.out.println("Given Array :" +Arrays.toString(arr));
		
		boolean swapped =false;
		for(int i=0 ; i<n-1;i++) {
			swapped=false;
			
			for(int j=0 ; j<n-i-1;j++) {
				if(arr[j] >arr[j+1]) {
					int temp= arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					swapped = true;
				}
			}
			if(!swapped) {
				break;
			}
		}
		
		System.out.println();
		System.out.println("Swapped Arrays : "+Arrays.toString(arr));

	}

}
