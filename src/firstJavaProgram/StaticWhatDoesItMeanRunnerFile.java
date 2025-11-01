package firstJavaProgram;

public class StaticWhatDoesItMeanRunnerFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		StaticWhatDoesItMean Joe = new StaticWhatDoesItMean("Joe", 10);
		StaticWhatDoesItMean.count = 10;
		System.out.println(Joe.count);

	}

}
