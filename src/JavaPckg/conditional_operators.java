package JavaPckg;

public class conditional_operators {

	public static void main(String[] args) {
		int age=22;
		if (age >=21)
		{
			System.out.println("Eligible to cast vote & participate");
		}
		else if ((age>=18) && (age<21))
		{
			System.out.println("only eligible to vote");
		}
		else {
			System.out.println("not eligible for voting and participation");
		}
}
}

