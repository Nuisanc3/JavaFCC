package firstJavaProgram;

import java.util.Scanner;

public class UserInputsScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Get input from user and print into console
//		Scanner sc = new Scanner(System.in);
//		String scanned = sc.next();
//
//		System.out.println(scanned);

		// Get integer from user
		// We need to use nextInt

//		Scanner sc = new Scanner(System.in);
//		int scanned = sc.nextInt();
//
//		System.out.println(scanned);

		// Now you cannot input Hello or Strings
		// You can't directly convert STring to int

		// Get boolean input from user, use nextboolean
//		Scanner sc = new Scanner(System.in);
//		boolean scanned = sc.nextBoolean();
//
//		System.out.println(scanned);

		// Get double
//		Scanner sc = new Scanner(System.in);
//		double scanned = sc.nextDouble();
//
//		System.out.println(scanned);

		// Fix crash while taking the input as any datatype
		// So code should be in a way that it does not crash

		Scanner sc = new Scanner(System.in);
		String scanned = sc.next();
		
		// Check the input, don't just convert
		
		int x = Integer.parseInt(scanned);

		System.out.println(x);

	}

}
