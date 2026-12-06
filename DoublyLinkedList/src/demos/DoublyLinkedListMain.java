package demos;

class DoublyLinkedList {
	Node head;
	Node tail;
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

	// Adding the Element At the front

	public void addAtFront(int data) {
		Node newNode = new Node(data);
		count++;
		while (head == null) {
			head = tail = newNode;
			return;
		}
		newNode.next = head;
		head.prev = newNode;
		head = newNode;
	}

	// Adding The Element At the End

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

	// Adding At the Elements in Position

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

	// Deleting the Element at the End

	public void deleteAtEnd() {
		tail = tail.prev;
		tail.next = null;
		count--;
	}

	// Deleting the Element at the front

	public void deleteAtFront() {
		head = head.next;
		head.prev = null;
		count--;
	}

	// Deleting the Element at the any position

	public void deleteAtPosition(int position) {
		Node current = head;
		for (int i = 0; i < position - 1; i++) {

			current = current.next;
		}
		current.next = current.next.next;
		current.next.prev = current;
		count--;

	}

	// Count the size of the LinkedList

	public int size() {
		System.out.println("The Size of the LinkedList is" + count);
		return count;
	}

	// Display the Forword direction

	public void displayForword() {
		Node temp = head;
		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.next;
			System.out.print("->" + " ");
		}
	}

	// Display the Backword direction

	public void displayBackword() {
		Node temp = tail;
		while (temp != null) {
			System.out.print(temp.data);
			temp = temp.prev;
			System.out.print("->" + " ");
		}
	}

}

public class DoublyLinkedListMain {

	public static void main(String[] args) {

		DoublyLinkedList dl = new DoublyLinkedList();
		dl.addAtFront(5);
		dl.addAtEnd(10);
		dl.addAtEnd(20);
		dl.addAtEnd(30);
		dl.addAtEnd(50);
		dl.addAtEnd(60);
		dl.addAtPosition(2, 15);

		dl.addAtFront(2);
//		System.out.println("\nDelete At the End");
//		dl.deleteAtEnd();
//		
//		System.out.println("\n Delete at the Front");
//		dl.deleteAtFront();

//		System.out.println("\nDelete at the Position");
		dl.deleteAtPosition(2);
		System.out.println("\nDisplay the Backword ");
		dl.displayBackword();
		System.out.println("\nDisplay the Forword");
		dl.displayForword();

		System.out.println("\nSize of the linked list :" + dl.size());
	}

}
