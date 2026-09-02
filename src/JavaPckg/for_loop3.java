package JavaPckg;

public class for_loop3 {

	public static void main(String[] args) {
		//take any random value for a
		int a=53, count=0;

		//8235/10=823 it will remove the decimal value, when we divide by single slash, i!(not) means until and unless i will not become 0
		for (a=53555;a!=0;a/=10) {
			count++;
		}
		System.out.println(count);
	}

}
