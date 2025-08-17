package Hashmap_op;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
public class Hashmap_Example {
public static void main(String[] args) {
	HashMap<String,Integer>Map=new HashMap<>();
	Scanner sc=new Scanner(System.in);
	System.out.println("enter no of students");
	int n=sc.nextInt();
	int id;
	String name;
	for(int i=0;i<n;i++)
	{
		System.out.println("enter id of student");
		 id=sc.nextInt();
		sc.nextLine();
		System.out.println("enter name of the student");
		 name=sc.nextLine();
		Map.put(name,id);
	}
	System.out.println("student name"+Map);
} 

}

