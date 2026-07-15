package module1;

public class CombinationOfMethods {
	
	CombinationOfMethods()
	{
		System.out.println("Constructor");
		
		}
	
	static void add()
	{
		System.out.println("Static");
		
	}

	void sub()
	{
		System.out.println("Non Static");
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("Main Method");
		add();
		CombinationOfMethods c1= new CombinationOfMethods();
		c1.sub();
		
				
		
	}

}
