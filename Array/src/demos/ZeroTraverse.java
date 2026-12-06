package demos;

import java.util.Arrays;

public class ZeroTraverse {

	public static void main(String[] args) {
		
		int arr[] = {3,0,21,5,0,0,8,0,9,0};
		int n=arr.length;
		int j=0;
		
		for(int i=0; i<n;i++) {
				if(arr[i] != 0) {
					int temp= arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
					j++;
				}
			
		}
		System.out.println(Arrays.toString(arr));

	}

}
