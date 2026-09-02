package JavaPckg;

public class Nested_ForLoop8 {

	public static void main(String[] args) {
		char ch='A';
		
		for(int i=1;i<=3;i++)
		{
			for(int j=1;j<=3;j++)
			{
				System.out.print(ch);
				ch++;
			}
			System.out.println();
			
		}

	}

}

//ch++ inside inner loop = letter changes every column → ABC
//ch++ outside inner loop = letter changes every row → AAA