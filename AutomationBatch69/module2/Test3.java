package module2;

//WAP on logical operators with AND, OR, AND-NOT and Or-not

public class Test3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    
		int a= 10;
		int b= 20;
		int c= 10;
		
		if( !(a==b && a==c))
		{
			System.out.println ("Statement1");
			}

		if(!(a==c || c>a)) 
		{ 
		System.out.println("Statemenet 2"); 
		} 

		else
		{
			System.out.println ("Statement3");
		} 
		
	}
}
	


