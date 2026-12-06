package demos;

class Stack {
	private int[] arr;
	private int maxsize;
	private int top;

	public Stack(int size) {
		this.maxsize = size;
		arr = new int[maxsize];
		top = -1;
	}

	public void push(int data) {
		if (isfull()) {
			System.out.println("Stack overflow ! cannot add element " + data);
		} else {

			arr[++top] = data;
			System.out.println("Push Value: " + data);
		}
	}

	public int pop() {
		if (isempty()) {
			System.out.println("Stack Empty ! cannot remove element ");
			return -1;
		} else {

			return arr[top--];
		}
	}

	public boolean isfull() {
		return (top == maxsize - 1);
	}

	public boolean isempty() {
		return (top == -1);
	}

	public void display() {
		if (isempty()) {
			System.out.println("Element is not present");
		} else {
			for (int i = top; i >= 0; i--) {
				System.out.println("Element in stack: " + arr[i]);
			}
		}
	}
}

public class StackUsingArray {
	public static void main(String[] args) {
		Stack s = new Stack(5);

		s.push(10);
		s.push(20);
		s.push(30);
		s.push(40);
		s.push(50);

		System.out.println("\nPopped Element: " + s.pop());

		System.out.println("\n After the Popping the stack ");
		s.display();
	}
}
