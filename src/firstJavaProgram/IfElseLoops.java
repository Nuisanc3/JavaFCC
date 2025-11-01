package firstJavaProgram;

import java.util.Scanner;

public class IfElseLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String s = sc.next();

		// if else basic loop

//		if (s.equals("Google")) {
//			System.out.println("You have typed in Google\nWe welcome you at Google Australia");
//		} else {
//			System.out.println("Uh oh, Please type Google");
//
//		}

		// else if - A little advanced

		if (s.equals("Google")) {
			System.out.println("You have typed in Google\nWe welcome you at Google Australia");
		} else if (s.equals("TCS")) {
			System.out.println("You are chosen for Google Australia!!!");
		} else if (s.equals("Infy")) {
			System.out.println("Google Australia is calling...");
		} else {
			System.out.println("Uh oh, Please type Google, That's your destinity");

		}

	}

}
