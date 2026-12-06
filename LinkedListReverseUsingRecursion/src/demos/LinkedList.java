package demos;


class Node {
	int data;
	Node next;
	
	
	public Node(int data)
	{
		this.data = data;
		this.next = next;
	}
}
class Linked {
	Node head;;
	
 public void addAtEnd(int data) {
	 Node newNode = new Node(data);
	 if(head==null) {
		 head = newNode;
		 return ;
	 }
	 
	 Node temp = head;
	 while(temp.next!=null) {
		 temp = temp.next;
	 }
	 temp.next = newNode;
 }
 
 public void display() {
	 Node temp = head;
	 while(temp!=null)
	 {
		 System.out.print(temp.data);
		 temp = temp.next;
		 System.out.print("->"+" ");
	 }
	 
 }
 
 public Node reverse(Node head) {
	 if(head.next==null)
		 return head;
	 Node newNode = reverse(head.next);
	 head.next.next = head;
	 head.next = null;
	 
 return newNode;
 }
}
public class LinkedList {

	public static void main(String[] args) {
		
		Linked ll = new Linked();
		ll.addAtEnd(10);
		ll.addAtEnd(20);
		ll.addAtEnd(30);
		ll.addAtEnd(40);
		ll.addAtEnd(50);
		
		ll.display();
		
		
		System.out.println("\n========================");
		System.out.println();
		ll.head=ll.reverse(ll.head);
		ll.display();
		
	}
}
