package firstJavaProgram;

public class InheritenceFromClasses extends Classes {

	private String sex;

	public InheritenceFromClasses(String name, int age, String sex) {
		super(name, age); // This is super important since our parent class "Classes" has it

		this.sex = sex;

	}
	// We are providing another way, so we can call it using three ways
	public InheritenceFromClasses(String name, int age) {
		super(name, age); // This is super important since our parent class "Classes" has it
		this.sex = "Male"; // This is the default value we are gong to assume if user does not provide it.

	} 
	
	public InheritenceFromClasses(String name) {
		super(name, 0); // This is super important since our parent class "Classes" has it
//		Hard coded age to 0 if they have not given age
		this.sex = "Male";


	} 


	public void print() {
		System.out
				.println("************************\nThis is from inherited class\n************************\nMy name is "
						+ this.name + ", I am " + this.age + " year old " + this.sex + ".");
	}
	// The following method is limited to this class only ; Won't be applicable to parent class
	
	public void ageSubtractor(int x ) {
		this.age -= x; 
	}

}
