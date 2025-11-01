package firstJavaProgram;

public class InnerAndOuterClasses {
	private class InnerClass {
		public void display() {
			System.out.println("This is an inner class");
		}
		
	}
	public class InnerClass2 {
		public void display() {
			System.out.println("This is an inner class the second");
		}
		
	}
	
		
	
	public void Inner() {
		InnerClass in = new InnerClass();
		in.display();
	}

}
