package firstJavaProgram;

public class CallingObjectsFromClassesFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Classes Joe = new Classes("Joe", 4);
//		Joe.print();
//		No longer needed since everytime we call the "Classes" print method will be 
//		Automatically called as I added it to the constructor method. 

		Classes Jill = new Classes("Jill", 44);
//		Jill.print();

		Classes Bill = new Classes("Bill", 40);
//		Bill.print();
		
		int x = Bill.getAge(); 
		System.out.println(x);
		
		Jill.setAge(10);
		Jill.print();


	}

}
