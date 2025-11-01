package firstJavaProgram;

import java.util.Scanner;

public class FirstLessonRevision {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println("Input your age");

		Scanner scanner = new Scanner(System.in);
		String userInput = scanner.next();

		int age = Integer.parseInt(userInput);

		if (age < 18) {
			System.out.println("You cannot enter the Horror show at Google Australia Entertainment centre");
			if (age < 12) {
				System.out.println("What's your favourite cartoon");
				String cartoon = scanner.next();
				if (cartoon.equals("Mr.Bean")) {
					System.out.println("Cool! I will play it on the TV for you");

				} else {
					System.out.println("Awesome! Don't worry at Google Australia TV centre you can watch any cartoon");
				}
			}

		} else {
			System.out.println("Enjoy the horror show at Google Australia Entertainment centre");
		}

	}

}
