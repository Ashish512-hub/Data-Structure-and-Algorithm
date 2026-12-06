package demos;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

public class SumOfExpression {
	public static void main(String[] args) {

		String infix = "2+(5*4)-4";
		System.out.println("Given Expression : " + infix);

		String postfix = convert(infix);
		System.out.println("Postfix Expression : "+convert(infix));
 
		System.out.println("The Evaluation of the given Expression: " + evalution(postfix));
	}

	public static String convert(String infix) {
		StringBuilder postfix = new StringBuilder();
		Deque<Character> stack = new ArrayDeque<Character>();

		for (char c : infix.toCharArray()) {

			if (Character.isDigit(c)) {
				postfix.append(c);
			} else if (c == '(') {
				stack.push(c);
			} else if (c == ')') {
				while (!stack.isEmpty() && stack.peek() != '(') {
					postfix.append(stack.pop());
				}
				stack.pop();
			} else {
				while (!stack.isEmpty() && getPrecedence(c) <= getPrecedence(stack.peek())) {
					postfix.append(stack.pop());
				}
				stack.push(c);
			}
		}
		while (!stack.isEmpty()) {
			postfix.append(stack.pop());
		}
		return postfix.toString();
	}

	public static int evalution(String postfix) {
		Stack<Integer> stack = new Stack<Integer>();

		for (char c : postfix.toCharArray()) {
			if (Character.isDigit(c)) {

				stack.push(c - '0');
			} else {

				int val2 = stack.pop();
				int val1 = stack.pop();

				switch (c) {
				case '+':
					stack.push(val1 + val2);
					break;
				case '-':
					stack.push(val1 - val2);
					break;
				case '*':
					stack.push(val1 * val2);
					break;
				case '/':
					stack.push(val1 / val2);
					break;
				}
			}
		}
		return stack.pop();
	}

	public static int getPrecedence(char ch) {
		switch (ch) {
		case '^':
			return 3;
		case '*':
		case '/':
			return 2;
		case '+':
		case '-':
			return 1;
		}
		return -1;
	}
}
