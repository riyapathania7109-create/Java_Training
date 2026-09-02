package JavaPckg;

import java.util.Scanner;

public class While_Loop5_ReverseANumber {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		
		System.out.println("Enter the number");
		int x=s.nextInt();
		int rem,rev=0; //rem=remainder
		
		while(x!=0) //or (x>0)
		{
			rem=x%10;    // % is for as it gives last digit and means x divide 10
			rev=rev*10+rem;
			x=x/10;   // /to remove the last digit of the number
		}
		System.out.println(rev);
		

	}

}
