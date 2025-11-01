package firstJavaProgram;

public class InterfaceToClassToRunnerFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InterfaceImplementation XLJ = new InterfaceImplementation();
		XLJ.speedUp(50);
		XLJ.changeGear(2);
		XLJ.display();
		
		int x = InterfaceVehicle.math(5); 
		System.out.println(x);

	}

}
