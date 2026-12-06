package demos;

import java.util.ArrayDeque;
import java.util.Currency;
import java.util.Deque;

class BinaryTree {
	Node root;
	int count;

	class Node {
		int data;
		Node left;
		Node right;

		public Node(int data) {
			this.data = data;
			this.left = null;
			this.right = null;
		}
	}

	public void insert(int data) {
		Node newNode = new Node(data);
		Node temp = root;
		if (root == null) {
			root = newNode;
			return;
		}

		while (true) {
			if (newNode.data < temp.data) {
				if (temp.left == null) {
					temp.left = newNode;
					break;
				}
				temp = temp.left;
			} else {
				if (temp.right == null) {
					temp.right = newNode;
					break;
				}
				temp = temp.right;

			}
		}

	}

	public void insertother(int data) {
		Node newNode = new Node(data);
		if (root == null) {
			root = newNode;
			return;
		}
		Node current = root;
		Node parent = null;

		while (current != null) {
			parent = current;
			if (newNode.data < current.data) {
				current = current.left;
			} else {
				current = current.right;

			}
		}
		if (newNode.data < parent.data) {
			parent.left = newNode;
		} else {
			parent.right = newNode;
		}
	}

	public void inOrder() {
		inOrder(root);
	}

	private void inOrder(Node root) {
		if (root == null) {
			return;
		}

		inOrder(root.left);
		System.out.print(root.data + " ");
		inOrder(root.right);

	}

	public void preOrder() {
		preOrder(root);
	}

	private void preOrder(Node root) {
		if (root == null) {
			return;
		}

		System.out.print(root.data + " ");
		preOrder(root.left);
		preOrder(root.right);
	}

	public void postOrder() {
		postOrder(root);
	}

	private void postOrder(Node root) {
		if (root == null) {
			return;
		}

		postOrder(root.left);
		postOrder(root.right);
		System.out.print(root.data + " ");

	}

	public int maxData() {
		if (root == null) {
			return 0;
		}

		Node current = root;
		while (current.right != null) {
			current = current.right;
		}
		return current.data;
	}

	public int minData() {
		if (root == null) {
			return 0;
		}
		Node current = root;
		while (current.left != null) {
			current = current.left;
		}
		return current.data;
	}

	public void inOrderIterative() {
		Deque<Node> stack = new ArrayDeque<>();

		Node current = root;

		while (!stack.isEmpty() || current != null) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			System.out.print(current.data + " ");
			current = current.right;

		}

	}

	public void preOrderIterative() {
		Deque<Node> stack = new ArrayDeque<>();

		stack.push(root);

		while (!stack.isEmpty()) {
			Node current = stack.pop();
			System.out.print(current.data + " ");

			if (current.right != null) {
				stack.push(current.right);
			}

			if (current.left != null) {
				stack.push(current.left);
			}
		}
	}

	public void kthSmallest(int k) {
		Deque<Node> stack = new ArrayDeque<>();

		Node current = root;

		while (!stack.isEmpty() || current != null) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			count++;
			if (count == k) {
				System.out.print(current.data);
			}

			current = current.right;

		}
		if (k > count) {
			System.out.println("Invalid Entry");
		}
	}

	public void heightTree() {
		System.out.println(heightTree(root));
	}

	private int heightTree(Node root) {
		if (root == null) {
			return -1;
		}
		int left = heightTree(root.left);
		int right = heightTree(root.right);

		return Math.max(left, right) + 1;
	}

	public boolean isSearch(int key) {
		Deque<Node> stack = new ArrayDeque<>();

		Node current = root;

		while (!stack.isEmpty() || current != null) {
			while (current != null) {
				stack.push(current);
				current = current.left;
			}
			current = stack.pop();
			if (current.data == key) {
				return true;
			}
			current = current.right;

		}
		return false;

	}
}

public class BinarySearchTree {

	public static void main(String[] args) {

		BinaryTree bt = new BinaryTree();
		bt.insertother(50);
		bt.insertother(20);
		bt.insertother(60);
		bt.insertother(40);
		bt.insertother(80);
		bt.insertother(90);
		bt.insertother(54);
		bt.insertother(57);

		System.out.println("INORDER TRAVERSAL :");
		bt.inOrder();

		System.out.println();
		System.out.println("\nPREORDER TRAVERSAL :");
		bt.preOrder();

		System.out.println();
		System.out.println("\nPOSTORDER TRAVERSAL :");
		bt.postOrder();

		System.out.println();
		System.out.println("\n The Maximun element in the tree is :" + bt.maxData());

		System.out.println("\n The Minimum element in the tree is :" + bt.minData());

		System.out.println("\n The Display the element in the Inorder Iterative method :");
		bt.inOrderIterative();

		System.out.println();

		System.out.println("\nThe Display the element in the PreOrder Iterative method");
		bt.preOrderIterative();

		System.out.println();

		System.out.println("\nThe Display the K th Smallest element in the Tree");
		bt.kthSmallest(4);

		System.out.println();
		System.out.println("\nThe Searching for the element then display the true/false :" + bt.isSearch(40));

		System.out.println();
		bt.heightTree();

	}

}
