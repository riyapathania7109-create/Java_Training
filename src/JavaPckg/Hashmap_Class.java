package JavaPckg;

import java.util.HashMap;

public class Hashmap_Class {

	public static void main(String[] args) {
		HashMap<Integer, String> a = new HashMap<>();    //keyword and a is a variable
		
		a.put(1, "Riya");         //key cannot be null. Only value can be null
		a.put(2, "Ishdeep");     //2 is the key and Ishdeep is the value
		
		System.out.println(a);
		
		System.out.println(a.get(2));  //to get particular key name
//      we can print by taking the keyname only 
		
		System.out.println(a.size());  //before removal
		
		a.remove(2);   //to remove the particular value, used to remove particular key and value
		System.out.println(a);
		
		System.out.println(a.size());  //to get the size of the hashmap. Length will not work //after removal
		
		a.clear();  //to clear the HashMap, will remove the whole key and value
		System.out.println(a);
		
	}

}
