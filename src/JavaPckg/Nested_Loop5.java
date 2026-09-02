package JavaPckg;

public class Nested_Loop5 {

	public static void main(String[] args) {
		char ch='A';
		while(ch<='Z')
		{
			System.out.println(ch);
//			ch=(char)(ch+2);
			//OR
			ch+=2;
		}

	}

}
