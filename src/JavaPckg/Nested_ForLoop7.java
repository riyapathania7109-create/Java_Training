package JavaPckg;

public class Nested_ForLoop7 {

	public static void main(String[] args) {
		
		
		for(int i=1;i<=3;i++)
		{
			char ch='A'; // reset to A for every new row
			for(int j=1;j<=3;j++)
			{
				System.out.print(ch);
				ch++;  // A -> B -> C
			}
			System.out.println();
			
		}

	}

}
