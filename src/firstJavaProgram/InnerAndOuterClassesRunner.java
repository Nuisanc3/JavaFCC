package firstJavaProgram;

public class InnerAndOuterClassesRunner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		InnerAndOuterClasses out = new InnerAndOuterClasses();
		out.Inner();
		
		// For the public one 
		InnerAndOuterClasses.InnerClass2 pubinnner = out.new InnerClass2();
		// Need to pay attention to this and practice 
		pubinnner.display();
		System.out.println("======End of Program======");

	}

}
