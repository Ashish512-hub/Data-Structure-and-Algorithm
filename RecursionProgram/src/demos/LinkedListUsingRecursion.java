package demos;

class Node {
	int data;
	Node next;

	public Node(int data) {
		this.data = data;
		this.next = null;
	}
}

class LinkedList {
	Node head;
	int count;

	// Adding the End position

	public void addAtEnd(int data) {
		Node newNode = new Node(data);
		count++;
		if (head == null) {
			head = newNode;
			return;
		}
		Node temp = head;
		while (temp.next != null) {
			temp = temp.next;
		}
		temp.next = newNode;
	}

	// Adding the front position

	public void addAtFront(int data) {
		Node newNode = new Node(data);
		count++;
		if (head == null) {
			head = newNode;
			return;
		}
		newNode.next = head;
		head = newNode;
	}

	// Adding the any position

	public void addAtPosition(int position, int data) {
		Node newNode = new Node(data);

		if (position < 0 || position > count) {
			System.out.println("Do not Add Element");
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

		Node temp = head;

		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}

		newNode.next = temp.next;
		temp.next = newNode;
		count++;

	}

	// Deleting at the Front
	public void deleteAtFirst() {
		head = head.next;
		count--;
	}

	// Deleting at the end position

	public void deleteAtEnd() {
		Node temp = head;
		while (temp.next.next != null) {
			temp = temp.next;
		}
		temp.next = null;
		count--;
	}

	// Deleting at the Any position

	public void deleteAtPosition(int position) {
		Node temp = head;
		for (int i = 0; i < position - 1; i++) {
			temp = temp.next;
		}
		temp.next = temp.next.next;
		count--;
	}

	// Counting the Element in LinkedList
	public void size() {
		System.out.println("Total Size :" + count);

	}

	// Deleting by value

	public void deleteByValue(int data) {
		Node temp = head;
		if (head.next == null) {
			deleteAtFirst();
			return;
		}
		while (temp.next.data != data) {
			temp = temp.next;

			if (temp.next == null) {
				System.out.println("This element is not present");
				return;
			}
		}
		temp.next = temp.next.next;
	}

	// Reversing the LinkedList
	public void ReverseLinked() {
		Node prev = null;
		Node current = head;
		Node next = null;

		while (current != null) {
			next = current.next;
			current.next = prev;
			prev = current;
			current = next;
		}
		head = prev;

		System.out.println("The Reversed");
	}

	// Display

	public void display() {
		Node temp = head;
		while (temp != null) {
			System.out.println(temp.data);
			temp = temp.next;
		}
	}

	public  int negativeCheck(Node temp, int count) {
		if (temp == null) {
			return count;
		}
		if (temp.data < 0) {
			count++;
		}
		return negativeCheck(temp.next, count);
	}

}

public class LinkedListUsingRecursion {
	public static void main(String[] args) {

		LinkedList linkedlist = new LinkedList();

		linkedlist.addAtEnd(-10);
		linkedlist.addAtEnd(20);
		linkedlist.addAtEnd(30);
		linkedlist.addAtEnd(-40);
		linkedlist.deleteAtEnd();

		linkedlist.addAtFront(5);

		linkedlist.addAtPosition(2, 8);
		linkedlist.addAtPosition(7, 60);
		linkedlist.deleteAtFirst();
		linkedlist.deleteAtPosition(1);
		linkedlist.addAtFront(3);
		linkedlist.deleteByValue(50);

		linkedlist.addAtEnd(50);
		linkedlist.addAtEnd(60);
		linkedlist.size();
		linkedlist.display();

		System.out.println("==============================");
		linkedlist.ReverseLinked();
		linkedlist.display();

		linkedlist.addAtEnd(-90);
		System.out.println();
		System.out.println("\nThe Negative Number present in the linked list is :" + linkedlist.negativeCheck(linkedlist.head, 0));

	}
}
