package Exception;

interface A{
	//void show(); // without argument
	//void show(String s); // with argument
	
	//String show(String s); // with return type
	
	//int add(int x, int y);
		
	int factorial(int n);
	
	
	
	
}

public class AgeExcetion {

	public static void main(String[] args) {
		
		/*
		 * A ref = (s)->System.out.println("Hello Aashif "+s);
		 * ref.show("welcome to TiT");
		 */
		/*
		 * A ref1 = (String s) -> "Hi"+s; System.out.println(ref1.show(" Welcome"));
		 */
		
		/*
		 * A ref2 = (a,b) -> a+b; System.out.println(ref2.add(12, 8));
		 * 
		 */
	//	A ref3 = (a,b) -> a+b; System.out.println(ref2.add(10, 34));
		 
		
		A r = (n) ->{
			int f = 1;
			for(int i = n; i>0;i--) {
				f*=i;
			}
			return f;
		};
		System.out.println(r.factorial(5));
		
	}

}
