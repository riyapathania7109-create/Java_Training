package JavaPckg;

import java.util.Arrays;
import java.util.Collections;

public class Array_Class_ReverseNo {

	public static void main(String[] args) {
		
		Integer[] b= {44,4,12,55};   //for collection method, we have to use this datatype method. It will give error in int method. Collection method is applicabke for this method only
//		Arrays.sort(b, Collections.reverseOrder());   //this method is for sorting in descending order
//		System.out.println(Arrays.toString(b));
		
		Collections.reverse(Arrays.asList(b)); 
		System.out.println(Arrays.toString(b));  //this method is for reversing the array irrespective of descending order eg 2,5,9,3 will be converted to 3,9,5,2. But first we have to create a list method

	}

}
