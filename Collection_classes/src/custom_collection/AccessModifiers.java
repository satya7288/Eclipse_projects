package custom_collection;

public class AccessModifiers {
	public int a=10;
	private int b=20;
	protected int c=0;
	int d=40;
	void display() {
		System.out.println("A"+a);
		System.out.println("B"+b);
		System.out.println("C"+c);
		System.out.println("D"+d);
	}
	public int getval() {
		return b;
	}
	public int getProtectval() {
		return c;
	}
	public int getDefaultval() {
		return d;
	}
	
}
