package demos;

import java.util.Arrays;

public class TemperatureGreater {

	public static void main(String[] args) {
		int temperature[] = { 73, 74, 75, 69, 71, 72, 76, 73 };

		int answer[] = new int[temperature.length];
		Arrays.fill(answer, 0);
		for (int i = 0; i < temperature.length; i++) {
			for (int j = i + 1; j < temperature.length; j++) {
				if (temperature[i] < temperature[j]) {

					answer[i] = temperature[j]-temperature[i];
					break;
				}
			}
		}

		System.out.println("Answer :" + Arrays.toString(answer));

	}
}
