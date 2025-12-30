package Collection;

import java.util.Deque;

public class Dequeue {

	public static void main(String[] args) {
		Deque<Integer> num = new ArrayDeque<>();
		num.offer(1);
		num.offer(5);
		num.offerLast(10);
		num.offerFirst(8);
		
		System.out.println("Deque elements: "+num);
		int first = num.peekFirst();
		
		System.out.println("First Element is: "+ first);
		int lastElement = num.peekLast();
		System.out.println("Last Element is: "+ lastElement);
	}

}
