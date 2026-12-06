package demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class InfixToPostfix {

	public static void main(String[] args) {

		String infix = "A+(B*C)-D";

		System.out.println("Given Expression : " + infix);
		System.out.println("Postfix Expression :" + convert(infix));

	}

	public static String convert(String infix) {
		StringBuilder postfix = new StringBuilder();
		Deque<Character> stack = new ArrayDeque<Character>();

		for (char c : infix.toCharArray()) {
			if (Character.isLetter(c)) {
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

	public static int getPrecedence(char ch) {
		switch (ch) {
		case '^':
			return 3;
		case '*', '/':
			return 2;
		case '+', '-':
			return 1;
		}
		return -1;
	}
}
