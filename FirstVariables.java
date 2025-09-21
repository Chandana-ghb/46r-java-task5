package final_finalize_finally_keywords;

public class FirstVariables {

//	final with Static Variable
//	We can initialize static final variables in two ways
//	1.Initialize at the time of declaration
//	2.Initialize in static block
	
	static final int b;
	static {
		b=20;
		System.out.println("Final Static Variable using static block: "+b);
	}
	
//	final with Non-Static Variable
//	We can initialize non-static final variables in three ways
//	1.Initialize at the time of declaration
//	2.Initialize in non-static block
//	3.Initialize in constructor method	
	
	final int c;
	{
		c=30;
		System.out.println("Final Non-Static Variable using non-static block: "+c);
	}
	
	final int d;
	FirstVariables(){
		d=40;
		System.out.println("Final Non-Static Variable using constructor method: "+d);
	}
	public static void main(String[] args) {
		new FirstVariables();
		
//		final with Local Variable
//		A final variable becomes a constant — once it’s assigned a value, it cannot be changed.
//		Separate declaration and separate initialization is possible but reinitialization is not possible.
//		declaration and initialization at a same point is possible but reinitialization is not possible.
		
		final int a;
		a=10;
		System.out.println("Final Local Variable: "+a);
		
			
	}
}
