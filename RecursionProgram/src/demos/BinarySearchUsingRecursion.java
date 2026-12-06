package demos;

class BinarySearch {
	int mid;

	public int search(int[] arr, int left, int right, int target) {

		mid = left + (right - left) / 2;

		if (arr[mid] == target) {
			return mid;
		} else if (arr[mid] < target) {
			return search(arr, mid + 1, right, target);
		}
		return search(arr, left, mid - 1, target);

	}
}

public class BinarySearchUsingRecursion {

	public static void main(String[] args) {

		int arr[] = { 4, 5, 6, 7, 1, 8, 9 };

		int left = 0;
		int right = arr.length - 1;
		int target = 8;

		BinarySearch b = new BinarySearch();
		int index = b.search(arr, left, right, target);

		System.out.println("The Element present in index :" + index);

	}

}
