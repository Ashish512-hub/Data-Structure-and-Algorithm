package demos;

class Queue {
	
	private int [] queue;
	private int maxSize;
	private int front;
	private int rear;
	
	
	public Queue(int size) {
		this.maxSize = size;
		this.queue = new int[maxSize];
		this.rear= -1;
		this.front = 0;
	}
	
	
	public void enqueue(int data) {
		if(rear == maxSize-1) {
			System.out.println("Queue is Full. cannot add new element");
		return;
		}
		rear = rear + 1;
		queue[rear] = data;
	}
	
	public int dequeue() {
		if(front > rear) {
			System.out.println("Queue is Empty");
			return -1;
		}
		int data = queue[front];
		front++;
		return data;
	}


	public void display() {
		for(int i=front; i<rear;i++) {
			System.out.println(queue[i]);
		}
		
	}
}

public class QueueUsingArray {

	public static void main(String[] args) {
		Queue q = new Queue(5);
		
		q.enqueue(10);
		q.enqueue(20);
		q.enqueue(30);
		q.enqueue(40);
		
		q.display();
		
		System.out.println("Remove:"+q.dequeue());
		System.out.println("Remove:"+q.dequeue());
		
		
		q.enqueue(40);
		q.display();
		

	}

}
