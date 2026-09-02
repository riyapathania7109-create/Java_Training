package JavaPckg;

public class Class_Daughter extends Class_Parents {
	
	public void car()
	{
		System.out.println("Pink Colour");
	}
	public void carname()
	{
		System.out.println("Nano");
	}
public static void main(String[] args) {
	Class_Parents p = new Class_Parents();   //taken the class name as an object, if same class is not taken it will give error
	p.car();
	p.carname();
	
	Class_Son s= new Class_Son();
	s.car();
	s.carname();
	
	Class_Daughter d = new Class_Daughter();
	d.car();
	d.carname();
}
}


