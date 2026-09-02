package JavaPckg;

public class Array_Class_EvenNo {

	public static void main(String[] args) {
		
		int a[]= {11,22,33,44,55};
//		           0,1 ,2, 3, 4
		System.out.println("Even numbers in the array");
		for (int i=0;i<a.length;i++)   //i is the index
		{
			if (a[i]%2==0)      // %2==0 means divisible by 2 → even number, a[i]%2 gives remainder when divided by 2
			{
				System.out.println(a[i]);
			}
		}

	}

}
