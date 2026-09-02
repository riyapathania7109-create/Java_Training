package JavaPckg;

import java.util.HashSet;
import java.util.Set;

public class Sets_Class {

	public static void main(String[] args) {
		Set<String> a = new HashSet<>();   //does not store duplicate value, but array can store duplicate value
		a.add("Riya");   //to add the value
		a.add("Ishdeep");
		System.out.println(a);
		
		a.remove("Ishdeep");
		System.out.println(a);

	}

}
