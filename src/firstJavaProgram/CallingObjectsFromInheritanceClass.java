package firstJavaProgram;

public class CallingObjectsFromInheritanceClass {

	public static void main(String[] args) {
		
		InheritenceFromClasses Max = new InheritenceFromClasses("Max", 55, "Male");
		Max.ageSubtractor(10);
		Max.print();
		
		InheritenceFromClasses Smack = new InheritenceFromClasses("Smack", 100);
		InheritenceFromClasses Jennifer = new InheritenceFromClasses("Jennifer");
		Smack.print();
		Jennifer.print();
		
		
		
		

	}

}
