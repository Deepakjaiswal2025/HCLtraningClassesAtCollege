package OopsConcept;

public abstract class TestAbstract {

	public static void main(String[] args) {
		B b =  new B();
		b.aboutA();
		b.show();
		b.displya();

	}

}

abstract class A {
	void displya() {
		System.out.println(" Abstract class A ");
	}
	void show() {
		 System.out.println("with boddy...");
	}
	abstract void aboutA();
}
class B extends A{
	void aboutA() {
		System.out.println("parent class of B");
	}
}

