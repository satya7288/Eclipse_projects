package Hashmap_op;

 class car
{ 
	void parts()
	{
		System.out.println("This is the super class - Having the best parts");
	}
	void engine()
	{
		System.out.println("Quality is high");
	}
}
 class vehicle extends car
 {
	 void parts()
		{
		  super.parts();
		}
	 
	 void super1()
	 {
		 
		 System.out.println("Performance based vehicle");
	 }
 }
 
public class SuperClass {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		vehicle obj = new vehicle();
		obj.super1();
		obj.parts();
		obj.engine();

	}

}
