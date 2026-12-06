package demos;

class stackLinked {
	Node top;

	class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public void push(int data) {
		Node newNode = new Node(data);
		if (top == null) {
			top = newNode;
			return;
		}

		newNode.next = top;
		top = newNode;
	}

	public int pop() {
		if (top == null) {
			System.out.println("Stack is Empty");
		}
		Node temp = top;
		top = top.next;
		int data = temp.data;
		return data;
	}

	public int peek() {
		if (top == null) {
			System.out.println("Stack is empty, nothing to peek");
			return -1;
		}
		return top.data;
	}

	public void display() {
		Node temp = top;
		if (temp == null) {
			System.out.println("Stack is Empty");
			return;
		}

		while (temp != null) {
			System.out.println("Elements in stack :" + temp.data);
			temp = temp.next;
		}

	}
}

public class StackUsingLinkedMain {

	public static void main(String[] args) {

		stackLinked sl = new stackLinked();
		sl.push(10);
		sl.push(20);
		sl.push(30);
		sl.push(40);

		System.out.println("\nPeeked Element in Stack : " + sl.peek());
		
		System.out.println("================================");

		sl.display();

		System.out.println("=================================");
		System.out.println("\nThe deleted Element :" + sl.pop());
	}

}
