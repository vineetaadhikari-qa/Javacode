package module1;

public class LogicalOperator1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a=100;
		int b=200;
		int c=400;
		if(a>50 && b==a) // AND means both
		{ 
			System.out.println("Statement1");
		}
	
		else
		{
			System.out.println("Statement2");
		}

		if(a==c || c>a) // AND means both
		{ 
			System.out.println("Statement3");
		}
	
		else
		{
			System.out.println("Statement4");
		}
}
}