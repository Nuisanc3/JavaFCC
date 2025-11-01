package firstJavaProgram;

public enum EnumTutorial {
	
	High(5), 
	Medium(3),
	Low(1);
	
	private int lvlNum;
	
	private EnumTutorial (int num) {
		this.lvlNum = num;
		
	}
	
	public int getlvl() {
		return this.lvlNum;
		
	}
	
	public int setlvl(int num) {
		return this.lvlNum = num;
		
	}

}
