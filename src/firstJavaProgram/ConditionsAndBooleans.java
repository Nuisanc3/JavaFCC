package firstJavaProgram;

public class ConditionsAndBooleans {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 6; 
		int y = 7; 
		int z = 10; 
		
		// Conditionals 
		// > < == <= >= !=
		
//		boolean compare = x != y;
//		System.out.println(compare);
		
		// Compare multiple with "||" and "&&"
		boolean compare = !(x > y || z < y); 
		System.out.println(compare);
		
		// WE can combine multiple things using an infinite chains
		// But it is hard to make sense out of, code should be clean and concise 
		// Moreover it should be readable 
		
		
		
		
		// Compare strings 
		
//		String x = "Hello"; 
//		String y = "Hell0"; 
//		
//		boolean comp = x == y; 
//		System.out.println(comp);

	}

}
