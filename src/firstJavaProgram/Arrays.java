package firstJavaProgram;

public class Arrays {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String[] newArray = new String[5];
		newArray[0] = "Hello";
		newArray[1] = "SAUMITRA";
		newArray[2] = "AI / Ml Enginner";
		newArray[3] = "Google";
		newArray[4] = "80 LPA package";

		// Smarter way to go about this

		int[] numArray = { 9, 8, 7, 6, 5 };

		String x = newArray[1];
		int y = numArray[1];
		System.out.println(x + "-" + y);

	}

}
