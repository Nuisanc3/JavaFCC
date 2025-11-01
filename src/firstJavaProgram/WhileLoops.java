package firstJavaProgram;

import java.util.Scanner;

public class WhileLoops {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc = new Scanner(System.in);

		// While loops

//		System.out.println("Type a number...");
//		int x = sc.nextInt();

//		int count = 0;
//		while (x != 10) {
//			System.out.println("Type 10...");
//			System.out.println("Type a number...");
//			x = sc.nextInt();
//			count++;
//	}

		// Do while loops
		int x;
		do {
			System.out.println("Type a number...");
			x = sc.nextInt();
		} while (x != 10);
	}
	
	

}
