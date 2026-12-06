package demos.example;

import java.util.ArrayDeque;
import java.util.Deque;


class HistogramLargestHeight {
	
	public static int largestReactangleArea(int [] heights) {
		int n = heights.length;
		Deque<Integer> stack = new ArrayDeque<Integer>();
		int maxArea=0;
		
		for(int i=0; i<n; i++) {
			int currentHeight = (i==n) ? 0 :heights[i];
			
			while(!stack.isEmpty() && currentHeight < heights[stack.peek()]) {
				int height = heights[stack.pop()];
				int width = stack.isEmpty() ? i : i - stack.peek()-1;
				maxArea = Math.max(maxArea, height * width);
			}
			stack.push(i);
		}
		return maxArea;
	}
	public static void main(String[] args) {
		int [] heigth = {2,1,5,6,2,3};
		
		System.out.println(largestReactangleArea(heigth));
	}
}

