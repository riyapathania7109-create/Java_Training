package JavaPckg;

public class Nested_ForLoop2 {

	public static void main(String[] args) {
		
		for (int i=1;i<=5;i++)
		{
			for(int j=1;j<=5;j++)
			{
				System.out.print(i);
//				removed ln form line 10
			}
			System.out.println();
//			line13 will move cursor to the next line
		}

	}

}
