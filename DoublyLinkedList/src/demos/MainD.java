package demos;

class DoubleLinked {
	Node tail;
	Node head;
	int count;

	class Node {
		int data;
		Node next;
		Node prev;

		public Node(int data) {
			this.data = data;
			this.next = null;
			this.prev = null;
		}
	}

	public void addAtFront(int data) {
		Node newNode = new Node(data);
		while (head == null) {
			head = tail = newNode;
			return;
		}

		newNode.next = head;
		head.prev = newNode;
		head = newNode;
	}

	public void addAtEnd(int data) {
		Node newNode = new Node(data);
		count++;
		while (head == null) {
			head = tail = newNode;
			return;
		}
		tail.next = newNode;
		newNode.prev = tail;
		tail = newNode;
	}

	public void addAtPosition(int position, int data) {
		Node newNode = new Node(data);
		Node current = head;

		for (int i = 0; i < position - 1; i++) {
			current = current.next;
		}

		newNode.next = current.next;
		newNode.prev = current;
		current.next.prev = newNode;
		current.next = newNode;
		count++;
	}

	public void deleteAtEnd() {
		tail = tail.prev;
		tail.next = null;

	}

	public void deleteAtFront() {
		head = head.next;
		head.prev = null;
	}

	public void deleteAtPosition(int position) {
		Node current = head;

		for (int i = 0; i < position - 1; i++) {
			current = current.next;
		}

		current.next = current.next.next;
		current.next.prev = current;

	}

	public void displayForword() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.next;
			System.out.print("->" + " ");
		}
	}

	public void displayBackword() {
		Node temp = tail;
		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.prev;
			System.out.print("->" + " ");
		}
	}
}

public class MainD {

	public static void main(String[] args) {
		DoubleLinked dl = new DoubleLinked();
		dl.addAtFront(10);
		dl.addAtFront(9);
		dl.addAtFront(8);
		dl.addAtFront(7);
		dl.addAtFront(6);
		dl.addAtEnd(20);
		dl.addAtPosition(5, 15);
		dl.deleteAtEnd();
		dl.deleteAtFront();

		System.out.println("\nDisplay the backword direction");
		dl.displayBackword();
		System.out.println();
		System.out.println("\nDisplay the forword direction");
		dl.displayForword();

		dl.deleteAtPosition(3);
		System.out.println("\nDisplay the forword direction");

		dl.displayForword();
		System.out.println();
		System.out.println("\nDisplay the backword direction");
		dl.displayBackword();

	}

}
