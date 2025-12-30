package Collection;

import java.util.ArrayList;

public class List {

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
	//	System.out.println(list.C);
		
		
		

	}

}
