package JavaPckg;

public class String_Class {

	public static void main(String[] args) {
		
		String FName="Riya", LName="Pathania", Location="Ludhiana";
		            //0123       //01234567          //01234567
		System.out.println(FName+LName+Location);  //concatenation-binding all the characters
		String output=String.format("My name is %s %s and location is %s" ,FName, LName, Location);  //%s for string
		System.out.println(output);
		
		String a="  My name is Riya Pathania  ";  //to find the length of the characters
		System.out.println(a);
		System.out.println(a.trim());  //trim extra space
		System.out.println(a.length());
		System.out.println(FName.charAt(2)); //to find the character at a particular number
		
		System.out.println(output.contains("Riya"));  //to check the particular sequence of characters is present or not and it is case sensitive as well
		System.out.println(FName.toUpperCase());
		System.out.println(FName.concat(" "+LName));
		
		
		

	}

}
