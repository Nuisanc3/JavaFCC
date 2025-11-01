package firstJavaProgram;

public class EnumRunnerFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		EnumTutorial first = EnumTutorial.High;
		String en = first.toString();
		EnumTutorial[] arr = EnumTutorial.values(); 
		
		for (EnumTutorial e: arr) {
			System.out.println(e);
		}

		if (first == EnumTutorial.High) {
			System.out.println(first);
		} else if (first == EnumTutorial.Low) {
			System.out.println(first);
		} else {
			System.out.println(first);
		}
		
		
		System.out.println(first.getlvl());
		first.setlvl(10);
		System.out.println(first.getlvl());
		

	}

}
