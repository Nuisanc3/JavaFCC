package firstJavaProgram;

import java.util.Scanner;

public class IntroductionToObjects {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner scan = new Scanner(System.in);

		// Scan is the object, we can do ops on the objects

//		scan.next(); // this is one example.
		// scan is the object
		// next is the method

		saumitra("Saumitra", 4);
		System.out.println(add2(6));
		System.out.println(exclaimationMark("Hi"));

	}

	// This is my first method in this course.

	public static void saumitra(String str, int x) {

		for (int i = 0; i < x; i++) {
			System.out.println(str);
		}

	}

	public static int add2(int x) {
		return x + 2;

	}

	public static String exclaimationMark(String x) {
		return x + "!";
	}
}
