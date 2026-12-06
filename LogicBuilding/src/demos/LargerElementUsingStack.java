package demos;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class LargerElementUsingStack {

	public static void main(String[] args) {

		int arr[] = { 4, 2, 1, 5, 3 };
		int answer[] = nextLarger(arr);
		System.out.println("Answer :" + Arrays.toString(answer));

	}

	public static int[] nextLarger(int arr[]) {
		int answer[] = new int[arr.length];
		Arrays.fill(answer, -1);

		Deque<Integer> stack = new ArrayDeque<Integer>();
		for (int i = 0; i < arr.length; i++) {
			while (!stack.isEmpty() && arr[stack.peek()] < arr[i]) {

				int index = stack.pop();
				answer[index] = arr[i];
			}
			stack.push(i);
		}
		return answer;
	}
}
