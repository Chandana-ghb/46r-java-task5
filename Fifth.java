package final_finalize_finally_keywords;

class Bird{
	public void wings(){
		System.out.println("2 wings");
	}
	
	@Override
	public void finalize() throws Throwable{
		System.out.println("Object deleted");
	}
}


public class Fifth {
	public static void main(String[] args) {
		Bird b=new Bird();
		b=null;
		System.gc();
//		Runtime.getRuntime().gc();
//		b.wings();
		System.out.println("Main method ends");
	}
}
