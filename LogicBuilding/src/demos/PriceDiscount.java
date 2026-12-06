package demos;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class PriceDiscount {
	public static void main(String[] args) {
		int prices[] = { 8, 4, 6, 2, 3 };
		int answer[] = priceDis(prices);
		System.out.println("Price :" + Arrays.toString(answer));
	}

	public static int[] priceDis(int prices[]) {
		int answer[] = Arrays.copyOf(prices, prices.length);
		Deque<Integer> stack = new ArrayDeque<>();

		for (int i = 0; i < prices.length; i++) {
			while (!stack.isEmpty() && prices[stack.peek()] >= prices[i]) {
				int index = stack.pop();
				answer[index] = prices[index] - prices[i];
			}
			stack.push(i);
		}
		return answer;
	}
}
