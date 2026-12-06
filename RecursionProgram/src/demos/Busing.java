package demos;

class BSearch {
	
	public static int search(int arr[], int left,int right,int target) {
		int mid;
		mid = left +(right-left)/2;
		
		if(arr[mid]==target) {
			return mid;
		}
		else if(arr[mid] > target) {
			return search(arr, mid -1, right, target);
		}
		return search(arr, left, mid+1, target);
		
	}
}


public class Busing {

	public static void main(String[] args) {
		int arr[] = {56,76,87,3,8,97};
		int left=0;
		int right=arr.length-1;
		int target=3;
		
		
		int index = BSearch.search(arr, left, right, target);
		System.out.println("The element present index :"+index);
	}

}
