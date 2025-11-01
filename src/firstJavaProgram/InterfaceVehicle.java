package firstJavaProgram;

public interface InterfaceVehicle {
	
	
	// You can implement this into different classes
	// You cannot create an instance of the interface
	
	
	final int gears = 5; // You have to make these final
	
	void changeGear (int a); 
	void speedUp(int a); 
	void slowDown (int a); 
	
	
	// Default method notes 
	default void out() {
		System.out.println("==== This is defaul method homie ====");
		
	}
	
	static int math(int b) {
		return b +=9;
	}

}
