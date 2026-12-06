package demos;

import java.util.Arrays;

public class Insertionsort {

	public static void main(String[] args) {
		
		int arr[] = {35,32,12,64,67,87,98,76,45};
		int n= arr.length;
		
		for(int i=1; i<n; i++) {
			int place =arr[i];
			int position=i-1;
			while(position >= 0 && arr[position]>place) {
				arr[position+1] = arr[position];
				position--;
			}
			arr[position+1]=place;
			
		}

		System.out.println("The sorted arrays :"+Arrays.toString(arr));
	}

}
