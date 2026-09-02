package JavaPckg;

import java.util.Arrays;

public class Array_Class {

	public static void main(String[] args) {
		
		int a[]= {1,3,11,8,2};
//		          0,1,2 ,3,4
		System.out.println(a[2]);
		
		
		System.out.println(a.length);    //finding the length
		Arrays.sort(a);                 //to sort the array
//		System.out.println(a);        //this will give incoded value ie will give output in other programming language so arrays converting to string is mandatory
		System.out.println(Arrays.toString(a));   //converted to string and printing the array as it is, it help us retrieve the value as shown in the array
		
		int sum=Arrays.stream(a).sum();  //to add the values inside the array
		
		System.out.println(sum);

		for(int i=0;i<a.length;i++) {   //to find even numbers in the array
			if(a[i]%2==0) {
				System.out.println(a[i]);
				
				
				
			}
		}
	}

}
