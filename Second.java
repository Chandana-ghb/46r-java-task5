package final_finalize_finally_keywords;

public class Second {
	static final int b;
	static {
		b=10;
		System.out.println("Final static variable with static block: "+b);
	}
	
	final int c;
	{
		c=30;
		System.out.println("Final non-static variable with non-static block: "+c);
	}
	
	final int d;
	Second(){
		d=40;
		System.out.println("Final non-static variable with constructor method: "+d);
	}
	public static void main(String[] args) {
		final int a=20;
		System.out.println("Final Local Variable: "+a);
		new Second();
	}
}
