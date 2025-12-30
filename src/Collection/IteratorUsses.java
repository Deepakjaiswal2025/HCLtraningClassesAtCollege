package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorUsses {

	public static void main(String[] args) {
		ArrayList<String> list = new ArrayList<String>();
		list.add("one");
		list.add("two");
		list.add("three");
		//System.out.println(list);  // [one, two, three]
		for(String s: list) {
			System.out.println(s);
		}
		System.out.println(list.size());
		
		Iterator<String> itr = list.iterator();
		while(itr.hasNext()) {
			System.out.println(itr.next());
		}
		
		// you can travels also using for each loop
		
	}

}
