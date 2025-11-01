package firstJavaProgram;

public class StaticWhatDoesItMean {

	protected static int count = 0;
	private String name;
	protected int age;

	public StaticWhatDoesItMean(String name, int age) {
		this.name = name;
		this.age = age;
//		this.count += 1; // This is okay.
		StaticWhatDoesItMean.count += 2; // We can also call like this since this is a static variable
		StaticWhatDoesItMean.display(name);
	
	
	}
	// Static cannot access any data
	// Only use static if you don't care about data, Just want to call
	// Then use static methods
	public static void display(String name) {
		System.out.println("I am a cool guy, Named "+ name);
	}

}
