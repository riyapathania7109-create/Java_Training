package JavaPckg;

public class Nested_ForLoop3 {

	public static void main(String[] args) {
		for(int i=1;i<=5;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(i);
//				removed ln from line 10
			}
			System.out.println();
		}

	}

}
