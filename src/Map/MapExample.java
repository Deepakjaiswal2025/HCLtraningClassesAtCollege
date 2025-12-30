package Map;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;

public class MapExample {

	public static void main(String[] args) {
		Map<Integer, String> map = new HashMap<Integer, String>();
		map.put(1, "deepak");
		map.put(2, "devansh");
		map.put(3, "Aasif");
	    map.put(4, "jayRaj");
	    for(Iterator<Entry<Integer, String>> iterator = map.entrySet().iterator(); iterator.hasNext();) {
	    	Map.Entry<Integer, String> m = iterator.next();
	    	System.out.println(m.getKey()+" "+m.getValue());
	    }

	}

}
