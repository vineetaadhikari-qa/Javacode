package module1;

public class ConditionalStatement1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10;
		int b=20;
		int c=30;
		if(a==b) {  //false
			System.out.println("1");
		}
		 
		if (b!=30) // true
		{
			System.out.println("2");
		}
		if (a<c) //true
		{
			System.out.println("3");
		}
       if (c>b) //true
       {
    	   System.out.println ("4");
       }
       
       if (c>=a) //true
       {
    	   System.out.println ("5");
       }
       if (b<=a) //false
       {
    	   System.out.println("6");
       }
       
       }
	}

