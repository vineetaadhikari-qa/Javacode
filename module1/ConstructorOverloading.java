package module1;

public class ConstructorOverloading {
	ConstructorOverloading(int a, double b) //local variables
	{
		this("Automation Batch 69"); //this calling statement
		System.out.println("Constructor 1");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ConstructorOverloading c1=new ConstructorOverloading (45, 6.3);
		ConstructorOverloading c2=new ConstructorOverloading (45.8, 6);
		// another syntax to create an object
		 //new ConstructorOverloading (45, 6.3);
		 //new ConstructorOverloading (45.8, 6); 
	}
	
		ConstructorOverloading(double a,int b) //local variables
		{
			System.out.println("Constructor 2");
		
	}
		ConstructorOverloading(String name) //local variables
		{
			System.out.println("Constructor 3");
		
	}

}
