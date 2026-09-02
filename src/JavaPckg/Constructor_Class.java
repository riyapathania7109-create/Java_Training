package JavaPckg;

public class Constructor_Class {
	//inside the class and outside the main class, we will create one extra method
	//no need to declare static keyword
	
	int a;
	Constructor_Class()    //method can be called but constructor cannot be called. it will load automatically
	{
		a=33;
	}

	
	
	public static void main(String[] args) {
		
		Constructor_Class obj = new Constructor_Class();   //create object
		System.out.println(obj.a);
		}
}
