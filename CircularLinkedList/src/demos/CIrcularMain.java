package demos;

class CircularList {
	Node tail;
	int count;

	class Node {
		Node next;
		int data;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public void addAtFront(int data) {
		Node newNode = new Node(data);
		count++;
		if (tail == null) {
			tail = newNode;
			tail.next = tail;
			return;
		}
		newNode.next = tail.next;
		tail.next = newNode;
	}

	public void addAtEnd(int data) {
		Node newNode = new Node(data);
		count++;
		if (tail == null) {
			tail = newNode;
			tail.next = tail;
			return;
		}
		newNode.next = tail.next;
		tail.next = newNode;
		tail = newNode;
	}

	public void addAtPosition(int position, int data) {
		if (position < 0 || position > count) {
			System.out.println("Do not add this position");
			return;
		}
		if (position == 0) {
			addAtFront(data);
			return;
		}
		if (position == count) {
			addAtEnd(data);
			return;
		}

		Node newNode = new Node(data);
		Node current = tail.next;

		for (int i = 0; i < position - 1; i++) {
			current = current.next;
		}

		newNode.next = current.next;
		current.next = newNode;
		count++;
	}

	public void deleteAtPosition(int position) {
		if (position < 0 || position >= count || tail == null) {
			System.out.println("Invalid position or empty list");
			return;
		}
		if (position == 0) {
			deleteAtFront();
			return;
		}
		if (position == count - 1) {
			deleteAtEnd();
			return;
		}

		Node current = tail.next;
		for (int i = 0; i < position - 1; i++) {
			current = current.next;
		}

		current.next = current.next.next;
		count--;
	}

	public void deleteAtEnd() {
		if (tail == null) {
			System.out.println("Do not Delete...");
			return;
		}
		if (tail.next == tail) {
			tail = null;
			count--;
			return;
		}

		Node current = tail.next;

		while (current.next != tail) {
			current = current.next;
		}

		current.next = tail.next;
		tail = current;
		count--;
	}

	public void deleteAtFront() {
		if (tail == null) {
			System.out.println("No Node to remove ");
			return;
		}
		if (tail.next == tail) {
			tail = null;
			count--;
			return;
		}
		tail.next = tail.next.next; 
		count--;
	}

	public void display() {
		if (tail == null) {
			System.out.println("List is empty.");
			return;
		}
		Node current = tail.next;
		do {
			System.out.print(current.data + " -> ");
			current = current.next;
		} while (current != tail.next);

	}

	public int size() {
		System.out.println("Size of the Circular Linked List: " + count);
		return count;
	}
}

public class CIrcularMain {
	public static void main(String[] args) {
		CircularList cl = new CircularList();
		cl.addAtFront(5);
		cl.addAtEnd(10);
		cl.addAtEnd(20);
		cl.addAtEnd(30);
		cl.addAtEnd(40);
		cl.addAtEnd(50);
		cl.addAtEnd(60);

		System.out.println("Initial List:");
		cl.display();

		System.out.println("\nAdding 25 at position 4:");
		cl.addAtPosition(4, 25);
		cl.display();

		System.out.println("\nDeleting at the end position:");
		cl.deleteAtEnd();
		cl.display();

		System.out.println("\nDeleting at the front position:");
		cl.deleteAtFront();
		cl.display();

		System.out.println("\nDeleting at index 2:");
		cl.deleteAtPosition(2);
		cl.display();
	}
}
