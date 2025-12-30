package Collection;
import java.util.Vector;
public class Vector {

	public static void main(String[] args) {
		Vector<Integer> v = new Vector<Integer>(3,2);
		System.out.println(v.size());
		System.out.println(v.capacity());
		v.addElement(1);
		v.addElement(3);
		v.addElement(4);
		//v.addElement(1);
		System.out.println(v.capcity());
		v.addElement(5);
	}

}
