package firstJavaProgram;

import java.util.Scanner;

public class ForLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Simple for loops
		// #######################################
		/*
		 * // int x = 0; int[] array = { 9, 1, 5, 2, 4, 7, 10, 6, 3, 8 };
		 * System.out.println("Please type value between 1-10"); Scanner lookingForValue
		 * = new Scanner(System.in); int z = lookingForValue.nextInt();
		 * 
		 * // i+=10, increments with 10
		 * 
		 * for (int i = 0; i < array.length; i++) { // System.out.println(i); if
		 * (array[i] == z) { System.out.println("Found value " + z + " at Index : " +
		 * i); }
		 */

		// Advanced for loops
		// #######################################

		// this is to skip whole counter variable (i) declaration saga where i <= xyz
		// and stuff

//		int[] arrayForAdvancedLoop = { 1, 2, 9, 8, 7, 6, 3, 4, 10, 5 };
//		int count = 0;
//		for (int element : arrayForAdvancedLoop) {
//			System.out.println(element + " is at index " + count);
//			count++;

		// Advanced for loops 2
		// #######################################

		int[] arrayForAdvancedLoop = { 1, 2, 9, 8, 7, 6, 3, 4, 10, 5 };
		String[] names = new String[5];
		Scanner sc = new Scanner(System.in);

		for (int i = 0; i < names.length; i++) {
			System.out.println("Input the names : ");
			String input = sc.nextLine();
			names[i] = input;

		}

		for (String n : names) {
			System.out.println(n);
			if (n.equals("Tim"))
				break; // Don't use alot
		}

	}

}
