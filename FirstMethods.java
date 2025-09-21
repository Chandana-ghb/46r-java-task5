package final_finalize_finally_keywords;

//	Final methods can be inheriated to child class but we can't write in child class .
//	Final methods can be overloaded.
//	Final methods can't be overrided only we can use final methods in subclasses.


class Parent{
	public final void displayInfo() {
		System.out.println("This is parent class");
	}
	public final void displayInfo(int a) {
		System.out.println("This is overloaded parent class");
	}
}

class Child extends Parent{
//	@Override
//	public final static void displayInfo() { 
//		System.out.println("This is parent class");
//	}
}

public class FirstMethods {
	public static void main(String[] args) {
		Child c=new Child();
		c.displayInfo();
		Parent p=new Parent();
		p.displayInfo(10);
	}
}
