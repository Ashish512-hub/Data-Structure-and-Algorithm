package demos;

import java.util.ArrayDeque;
import java.util.Deque;

public class BinaryConvertion {
    public static void main(String[] args) {
       
    	Deque<Integer> stack = new ArrayDeque<Integer>();
    	
    	int n=5;
    	for(int i=1 ; i<=n; i++) {
    		int x = i;
    		while(x>0) {
    			stack.push(x%2);
    			x =x / 2;
    			
    		}
    		
    		while(!stack.isEmpty()) {
    			System.out.print(stack.pop());
    	
    		}
    		System.out.println();
    	}
    }
}
