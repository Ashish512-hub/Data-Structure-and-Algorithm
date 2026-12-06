package demos;

import java.util.Arrays;

public class NewBubble {

	public static void main(String[] args) {
		
		int arr[] = {34,54,56,87,12,32,98,45,90,76};
		int n= arr.length;
		
		 boolean swapped = false; 
		for(int i=0; i<n;i++) {
			swapped = false;
			for(int j=0; j<n-i-1; j++) {
				if(arr[j] > arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
					swapped=true;
 				}
			}
			if(!swapped){
				break;
			}
		}
		System.out.println("The Swapped array is :"+Arrays.toString(arr));

	}

}
