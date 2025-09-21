package final_finalize_finally_keywords;

//	The finally block in Java is used in exception handling to ensure that a section of code is always executed — whether an exception occurs or not.
//  When we write System.exit(0) then the finally block will not execute.

public class Third {
	public static void main(String[] args) {
		try {
			System.out.println(5/0);
		}
		catch(Exception e) {
			System.out.println("Executed");
		}
		finally {
//			System.exit(0);
			System.out.println("Stop");
		}
	}
}
