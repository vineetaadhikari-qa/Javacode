package module1;

public class Assignment43 {

	public int java=100; 
	protected int python=100; 
	int ruby=100; 
	private int dotnet=100; 

	public static void add() //your house 
	{ 
	int a=100;//local variable 
	int b=200;//local variable 
	int c=b+a;//local variable 
	System.out.println(c); 
	} 
	protected static void sub() //negbour house 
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
		Assignment43 a1=new Assignment43(); 
	System.out.println(a1.java); 
	System.out.println(a1.python); 
	System.out.println(a1.ruby); 
	System.out.println(a1.dotnet); 

	add(); 
	sub(); 
	mul(); 
	div(); 
	mod(); 




	} 
	}

