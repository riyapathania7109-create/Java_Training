package JavaPckg;

import java.util.Scanner;

public class Scanner_Class {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter your name");
		String a=s.nextLine();
		System.out.println(a);
		
		System.out.println("Enter a number");
		int b=s.nextInt();
		System.out.println(b);

	}

}
