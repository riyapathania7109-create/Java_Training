package JavaPckg;

import java.util.Scanner;

public class Scanner_Class2 {

	public static void main(String[] args) {
		Scanner s=new Scanner(System.in);
		System.out.println("enter table of:");
		int x=s.nextInt();
		System.out.println("enter the table count:");
		int y=s.nextInt();
		
		int table;
		for(int i=0;i<=y-1;i++)
		{
			table=(y-1)*x;
			System.out.println(+x+"*"+(y-i)+"="+table);
		}

	}

}
