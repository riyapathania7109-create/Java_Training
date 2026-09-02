package JavaPckg;

import java.util.Scanner;

public class Scanner_Class1 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter a number");
		int q=s.nextInt();
		System.out.println(q);
		int sum=0;
		for (int i=0;i<=q;i++) 
		{
			sum=i+sum;
//			i will be added to sum and stored in sum variable and i value will be incremented until q
//			if we take number 5 it will give the output like 0+1+2+3+4+5 and it will print 15
//			it will print till i will not become a
		}
		System.out.println(sum);

	}

}
