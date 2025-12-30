package Collection;

import java.util.ArrayDeque;

public class ArrayDeueueExpl {

	public static void main(String[] args) {
		ArrayDeque<String> ad = new ArrayDeque<>();
		ad.push("one");
		ad.push("two");
		ad.push("three");
		ad.push("four");
		System.out.println(ad.pop());
		while(ad.peek() != null) {
			System.out.println(ad.pop());
		}
		

	}

}
