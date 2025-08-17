package Hashmap_op;
class A
{
	void display()
	{
		System.out.println("i am class A");
	}
}
class B extends A
{
	void display()
	{super.display();
		System.out.println("i am class B");
	}
}
class methodoveride{
public static void main(String args[])
{
	A obj=new B();
	obj.display();
}
}


