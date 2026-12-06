package demos;

class CircularLinked {
	Node tail;

	class Node {
		int data;
		Node next;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public void addAtEnd(int data) {
		Node newNode = new Node(data);
		if (tail == null) {
			tail = newNode;
			tail.next = tail;
			return;
		}

		newNode.next = tail.next;
		tail.next = newNode;
		tail = newNode;
	}

	public void addAtFront(int data) {
		Node newNode = new Node(data);
		if (tail == null) {

			tail = newNode;
			tail.next = tail;
			return;
		}
		newNode.next = tail.next;
		tail.next = newNode;

	}

	public void display() {
		Node current = tail.next;
		do {
			System.out.print(current.data + "->");
			current = current.next;
		} while (current != tail.next);
	}

}

public class CircularLinkedList {

	public static void main(String[] args) {
		CircularLinked circular = new CircularLinked();

		circular.addAtEnd(10);
		circular.addAtEnd(20);
		circular.addAtFront(5);
		circular.addAtEnd(30);
		circular.addAtEnd(40);
		circular.addAtEnd(50);

		System.out.println("\nPrint The Circular Linked List ");
		circular.display();

	}

}
