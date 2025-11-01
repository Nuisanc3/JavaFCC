package firstJavaProgram;

public class MethodOverloadingAndObjectComparisonsRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MethodOverloadingAndObjectComparisons Saumitra = new MethodOverloadingAndObjectComparisons("Saumitra");
		MethodOverloadingAndObjectComparisons Jill = new MethodOverloadingAndObjectComparisons("Jill");

		// Comparing both
//		System.out.println(Saumitra == Jill);
		// Even though name is same on the right side, they will be false
		// Both are different objects.

		// We created a method in the class file to copare based on Names.
		// So now if the name is same, it will return true.
		System.out.println(Jill.compare(Saumitra));
		System.out.println(Jill.compareTo(Saumitra));

		// We have added toString method in the class file
		// Java knows it has to print the string instead of the memory location of that
		// object. You don't even have to call it in the runner file
		// So now if you do Sysout on Saumitra you will see Saumitra (Name which we
		// passed to the instance)
		// You will not see random numbers

		System.out.println(Saumitra);
	}

}
