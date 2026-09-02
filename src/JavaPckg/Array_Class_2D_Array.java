package JavaPckg;

import java.util.Arrays;

public class Array_Class_2D_Array {

	public static void main(String[] args) {
		
		
		int c[][] = {{12,33,55},{44,66,89},{44,55,66}};
//		                  0    ,     1    ,     2
//		using for loop (nested for loop-loop inside the loop)
		for (int i=0;i<c.length;i++)
		{
			for (int j=0;j<c[i].length;j++)
			{
				if (j<2)
				System.out.print(c[i][j]+",");
				else  //if j=2 then condition will be forwarded to the else statement and no commas will be printed
				System.out.print(c[i][j]);	//for not getting commas in the end
			}
			System.out.println();
		}

	}

}

//c[0][0]=12;
//c[1][1]=33;
//System.out.println(Arrays.toString(c));    //will not give output as this method is not yet developed for 2D array
//System.out.println();
