package demos;

import java.util.Arrays;

public class LastOccurance {
	
	public static int findlastoccurance(int []arr, int target)
	{
		int left =0;
		int right=arr.length-1;
		int result=0;
		
		while(left<=right)
		{
			int mid = left +(right-left)/2;
			if(arr[mid]==target)
			{
				result= mid;
				left = mid+1;
			}
			else if(arr[mid]<target)
			{
				left=mid+1;
			}
			else {
				right=mid-1;
			}
		}
		return result;
	}

	public static void main(String[] args) {
		
		int arr[] = {1,4,5,5,6,7,8,9,9};
		int target =9;
		
		System.out.println(Arrays.toString(arr));
		
		System.out.println();
		
		int index = findlastoccurance(arr,target);
		System.out.println("The Last occurance of "+target+ " is at index :"+index);
	}

}
