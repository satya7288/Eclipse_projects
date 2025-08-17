package custom_collection;
import modifiers.ThirdClass;
public class Main {
	public static void main(String[] args) {
		AccessModifiers  obj = new AccessModifiers();
		SecondClass obj1=new SecondClass();
		ThirdClass obj2=new ThirdClass();
		obj.display();
		obj1.display1();
		obj2.display3();
	}
}
