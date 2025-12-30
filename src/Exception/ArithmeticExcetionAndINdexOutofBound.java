package Exception;

import java.util.Scanner;

public class ArithmeticExcetionAndINdexOutofBound {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
	    System.out.println("enter the sizee of array");
	    
		int n = sc.nextInt();
		int[] arr = new int[n];
		
		System.out.println("enter the element");
		for(int i =0;i<n;i++) {
			arr[i] = sc.nextInt();
		}
		
		// {5, 0}
		for(int i =0;i<n-1;i++) {
			try {
				System.out.println(arr[i]/arr[i+1]);
			}
		}

	}

}
