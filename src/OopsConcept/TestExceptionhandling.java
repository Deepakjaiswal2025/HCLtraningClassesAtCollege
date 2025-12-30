package OopsConcept;
//import java.lang.*;
import java.lang.ArithmeticException;
import java.util.Scanner;

public class TestExceptionhandling {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number a and b...");
		int a = sc.nextInt();
		int b  =sc.nextInt();
	       System.out.println(a+b);
	       System.out.println(a-b);
	       System.out.println(a*b);
	       
       
		try {
			// sts which may generate exception.
			int ans = a/b;
		    System.out.println(ans);
		    System.out.println(a%b);
		}
		catch(ArithmeticException e) {
			System.out.println("excpetion  : "+e);
		}
		finally { // we can write  sts  which are execute all time even exceptions are occur or not  
			System.out.println("Hello HCL Team...");
			System.out.println("I'm Deepak future of HCL Organization.....!");
		}

	}

}
