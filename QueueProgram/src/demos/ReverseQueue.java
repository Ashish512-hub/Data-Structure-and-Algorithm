package demos;

import java.util.Stack;

class Circular1 {
	private int[] queue;
	private int rear;
	private int front;
	private int maxSize;
	private int count;

	public Circular1(int size) {
		this.maxSize = size;
		this.queue = new int[maxSize];
		this.rear = -1;
		this.front = 0;
		this.count = 0;
	}

	public void reverseFirstK(int k) {
		if (count == 0 || k > count || k <= 0) {
			System.out.println("Invalid number of elements to reverse.");
			return;
		}

		Stack<Integer> stack = new Stack<>();

		for (int i = 0; i < k; i++) {
			stack.push(dequeue());
		}

		while (!stack.isEmpty()) {
			enqueue(stack.pop());
		}

		int remainingElements = count - k;
		for (int i = 0; i < remainingElements; i++) {
			enqueue(dequeue());
		}
	}

	public void enqueue(int data) {
		if (count == maxSize) {
			System.out.println("Queue is full. Can't add: " + data);
			return;
		}
		rear = (rear + 1) % maxSize;
		queue[rear] = data;
		count++;
	}

	public int dequeue() {
		if (count == 0) {
			System.out.println("Queue is empty");
			return -1;
		}
		int data = queue[front];
		front = (front + 1) % maxSize;
		count--;
		return data;
	}

	public void display() {
		if (count == 0) {
			System.out.println("Queue is empty.");
			return;
		}
		int index = front;
		for (int i = 0; i < count; i++) {
			System.out.print(queue[index] + " ");
			index = (index + 1) % maxSize;
		}
		System.out.println();
	}
}

public class ReverseQueue {
	public static void main(String[] args) {
		Circular1 q = new Circular1(5);

		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		q.enqueue(50);

		System.out.print("Original Queue: ");
		q.display();

		int k = 3;
		System.out.println("\n--- Reversing first " + k + " elements ---");
		q.reverseFirstK(k);

		System.out.print("Modified Queue: ");
		q.display();
	}
}
