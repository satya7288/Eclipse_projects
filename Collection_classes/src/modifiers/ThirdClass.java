package modifiers;
import custom_collection.AccessModifiers;
public class ThirdClass{
	AccessModifiers obj = new AccessModifiers();
	public void display3() {
		System.out.println("A"+obj.a);
		System.out.println("B"+obj.getval());
		System.out.println("C"+obj.getProtectval());
		System.out.println("D"+obj.getDefaultval());
	}
}
