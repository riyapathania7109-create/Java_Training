package JavaPckg;

public class Nested_ForLoop11 {

	public static void main(String[] args) {
		
		for(int i=1;i<=4;i++) // 4 rows
		{
//			print spaces
			for(int j=4;j>i;j--) // 3,2,1,0 spaces
			{
				System.out.print(" ");
			}
			
//			print stars
			for(int k=1;k<=i;k++) // 1,2,3,4 stars
			{
				System.out.print("*");
			}
			System.out.println();
		}

	}
}


