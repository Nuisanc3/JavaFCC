package firstJavaProgram;

public class MethodOverloadingAndObjectComparisons implements Comparable<MethodOverloadingAndObjectComparisons> {
	
	private String name; 
	
	public MethodOverloadingAndObjectComparisons (String name) {
		this.name = name; 
	}
	
	public boolean compare(MethodOverloadingAndObjectComparisons other) {
		if (this.name== other.name) {
			return true;
		} else {
			return false; 
		}
	}
	public int compareTo(MethodOverloadingAndObjectComparisons other) {
		return this.name.compareTo(other.name); 
	}
	
	public String toString() {
		return "Sir Dr."+this.name+" the Great"; 
	}

}
