package demos;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

public class TemperaturegreaterUsingStack {

	public static void main(String[] args) {

		int temperature[] = { 73, 74, 75, 71, 69, 72, 76, 73 };
		int answer[] = dailyTemperature(temperature);
		System.out.println("Temperature :" + Arrays.toString(answer));
	}

	public static int[] dailyTemperature(int temperature[]) {
		int answer[] = new int[temperature.length];
		Arrays.fill(answer, -1);

		Deque<Integer> stack = new ArrayDeque<Integer>();
		for (int i = 0; i < temperature.length; i++) {
			while (!stack.isEmpty() && temperature[stack.peek()] < temperature[i]) {

				int index = stack.pop();
				answer[index] = i - index;
			}
			stack.push(i);
		}
		return answer;
	}
}
