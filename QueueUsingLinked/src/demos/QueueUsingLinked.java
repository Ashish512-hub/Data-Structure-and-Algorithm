package demos;

class QueueLinked {
	Node front;
	Node rear;
	int count;

	class Node {
		Node next;
		int data;

		public Node(int data) {
			this.data = data;
			this.next = null;
		}
	}

	public void enqueue(int data) {
		Node newNode = new Node(data);
		count++;
		if (front == null) {
			front = rear = newNode;
			return;

		}

		rear.next = newNode;
		rear = newNode;

	}

	public int dequeue() {
		int data = front.data;
		front = front.next;

		if (front == null) {
			rear = null;
			
		}
		count--;
		return data;
		
	}

	public int peek() {
		Node temp = front;
		return front.data;
	}

	public int size() {
		System.out.println("The Size of Queue :"+count);
		return count;
		
	}
	public void display() {
		Node temp = front;
		while (temp != null) {
			System.out.println("" + temp.data);
			temp = temp.next;
		}

	}
}

public class QueueUsingLinked {

	public static void main(String[] args) {

		QueueLinked queue = new QueueLinked();

		queue.enqueue(10);
		queue.enqueue(20);
		queue.enqueue(30);
		queue.enqueue(40);
		queue.enqueue(50);

		System.out.println("\nThe Deleted Element :" + queue.dequeue());

		System.out.println("\nThe Peek Element " + queue.peek());
		System.out.println("\nRemining Queue");
		queue.display();
		queue.size();
	}

}
