package custom_collection;

public class SecondClass {
	AccessModifiers obj=new AccessModifiers();
	void display1() {
		System.out.println("A:"+obj.a);
		System.out.println("B:"+obj.getval());
		System.out.println("C:"+obj.c);
		System.out.println("D:"+obj.d);
	}
}
