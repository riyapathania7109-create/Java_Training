package JavaPckg;

public class ClassC extends ClassA {   //child class, we cannot extend multiple parent classes, only one will work
//A is inherited in C, so automatically class B will be inherited in Class C. This is called multi-level inheritance
	static double c=5.5;
	
	public static void main(String[] args) {
		
		System.out.println(a);
		System.out.println(b);
		System.out.println(c);

	}

}
