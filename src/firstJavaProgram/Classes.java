package firstJavaProgram;

public class Classes {

	// Private vs Public -- Use private always
	// What is protected ?
//	private String name;
//	private int age;
// Changing them to public to be able to use in the inherited class
	public String name;
	protected int age;

	// Constructor

	public Classes(String name, int age) {
		this.name = name;
		this.age = age;
//		add5YearsToTheAge();
//		print(); // we use this when we have to call this method every time this class is called

	}

	public void print() {
		System.out.println("Patien's name is " + this.name + " and they are " + this.age + " years old");
	}

	protected int getAge() {
		return this.age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	private int add5YearsToTheAge() {
		return this.age + 5;

	}

}
