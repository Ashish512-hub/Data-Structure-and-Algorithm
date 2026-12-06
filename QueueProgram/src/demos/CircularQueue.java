package demos;

class Circular {
	private int[] queue;
	private int rear;
	private int front;
	private int maxSize;
	private int count;

	public Circular(int size) {
		this.maxSize = size;
		this.queue = new int[maxSize];
		this.rear = -1;
		this.front = 0;
		this.count = 0;
	}

	public void enqueue(int data) {
		if (count == maxSize) {
			System.out.println("Queue is full. Can't add new element: " + data);
			return;
		}
		rear = (rear + 1) % maxSize;
		queue[rear] = data;
		count++;
		System.out.println("Adding Element in queue: " + queue[rear]);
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
		System.out.print("Current Queue elements: ");
		int index = front;
		for (int i = 0; i < count; i++) {
			System.out.print(queue[index] + " ");
			index = (index + 1) % maxSize;
		}
		System.out.println();
	}
	public int peek() {
		return queue[front];
	}

}

public class CircularQueue {
	public static void main(String[] args) {

		Circular q = new Circular(5);

		q.enqueue(100);
		q.enqueue(200);
		q.enqueue(300);
		q.enqueue(400);

		System.out.println("Dequeued: " + q.dequeue());
		System.out.println("Dequeued: " + q.dequeue());
		System.out.println("Dequeued: " + q.dequeue());
		

		q.display();

		q.enqueue(50);
		q.enqueue(60);
		q.enqueue(70);

		System.out.println("The peek :"+q.peek());
		q.display();
	}
}
