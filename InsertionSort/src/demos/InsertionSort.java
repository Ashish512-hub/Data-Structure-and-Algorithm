package demos;

import java.util.Arrays;

public class InsertionSort {

	public static void main(String[] args) {
		
		int arr[] = {34,65,23,12,89,45,66};
		System.out.println("Before sorting array "+Arrays.toString(arr));
		int n= arr.length;
		
		for(int i=1; i<n; i++) {
			int place =arr[i];
			int position = i-1;
			while(position >= 0 && arr[position]>place) {
				arr[position+1] = arr[position];
				position --;
			}
			arr[position+1] = place;
		}
		System.out.println("After sorting arrays"+Arrays.toString(arr));

	}

}
