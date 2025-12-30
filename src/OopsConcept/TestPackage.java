package OopsConcept;
import java.util.Scanner; // used for takin input form the user...
import java.util.ArrayList; // to declear ArrayList
public class TestPackage { // package is collection classes, Interfaces, and other methods
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Take input from user.....");
		String name = sc.nextLine();
		String DoB = sc.nextLine();
		int age = sc.nextInt();
		
		System.out.println("name  : "+ name);
		System.out.println("DOB  : "+ DoB);
		System.out.println("age  : "+ age);
		
	}

}
