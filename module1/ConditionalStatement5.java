package module1;

public class ConditionalStatement5 {  //Nested if else block

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=20;
		int c=30;
		
		if (a<b)
		{
			System.out.println("Line 1");
			if (b<c)
			{
				System.out.println("Line 2");
			}
			else
			{
				System.out.println("Line 3");
			}
		}
		else
		{
			System.out.println("Line 4");
		}
	}

}
