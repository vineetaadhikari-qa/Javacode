package module1;
//Access Specifier for methods
public class Assignment42 {
	
	public static void add() //your house 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b+a;//local variable 
	System.out.println(c); 
	} 
	protected static void sub() //neighbour house 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b-a;//local variable 
	System.out.println(c); 
	} 
	static void mul() 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b*a;//local variable 
	System.out.println(c); 
	} 
	private static void div() 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b/a;//local variable 
	System.out.println(c); 
	} 
	static void mod() 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b%a;//local variable 
	System.out.println(c); 
	} 
	public static void main(String[] args) 
	{ 
	add(); 
	sub(); 
	mul(); 
	div(); 
	mod(); 


	} 
	}

