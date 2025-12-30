package Generics;

class TestGen <T>{
	void show( T i) {
		System.out.println("Value "+ i);
	}
}
public class Test {

	public static void main(String[] args) {
       TestGen<Integer> obj1  = new TestGen<Integer>();
       obj1.show(10);
       TestGen<Double> obj2  = new TestGen<Double>();
       obj2.show(12.00);
       TestGen<Float> obj3  = new TestGen<Float>();
       obj3.show(16.0f);
       
       TestGen<String> obj4  = new TestGen<String>();
       obj4.show("Deepak Jaiswal");
//       TestGen<Integer, String> obj5  = new TestGen<Integer, String>();
//       obj5.show(10, "Deepak");
       

	}

}
