package JavaPckg;

import java.util.Scanner;

public class While_Loop6_PalindromeNum {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("Enter the number");
		int x=s.nextInt();  //method to take input from user and value is storing in variable x
		int rev=0,y=x;  //took a variable y, x value is after storing in y and y will be constant
		
		while(x>0)
		{
			int rem=x%10;  
			rev=rev*10+rem;
			x=x/10;
		}
		System.out.println(rev);
		if (rev==y)
		{
			System.out.println("Number is Palindrome");
		}
		else
		{
			System.out.println("Number is not Palindrome");
		}

		
	}

}
