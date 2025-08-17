package custom_collection;

import java.util.HashMap;

public class Hashmap_Example {

	public static void main(String[] args) {
		HashMap<String,String> map=new HashMap<>();
		map.put("india", "New delhi");
		map.put("Sri lanka","colombo");
		map.put("China","Beijing");
		map.put("Nepal", "Katmandu");
		
		//System.out.println(map.get("india"));
		int capacity=16;
		int hash=map.get("india").hashCode();
		int index= Math.abs(hash% capacity);
		System.out.println(hash);
		
		System.out.println(index);

	}
}
