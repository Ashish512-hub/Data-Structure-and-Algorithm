package demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class MinStackElement {
	private Deque<Integer> stack = new ArrayDeque<>();
	private Deque<Integer> minstack = new ArrayDeque<>();

	public void push(int data) {
		stack.push(data);

		if (minstack.isEmpty() || data <= minstack.peek()) {
			minstack.push(data);
		} else {
			minstack.push(minstack.peek());
		}
	}

	public void pop() {
		if (!stack.isEmpty()) {
			minstack.pop();
		}

	}

	public Integer getMin() {
		if (minstack.isEmpty()) {
			return null;
		}
		return minstack.peek();
	}

	public static void main(String[] args) {
		MinStackElement s = new MinStackElement();
		s.push(5);
		s.push(10);
		s.push(7);
		s.push(3);

		s.push(14);
		System.out.println("Min: " + s.getMin()); // Output: 3
		s.pop();
	}
}
