package module1;
//WAP For demonstrating multiple-level inheritance using 4 parent interfaces.

interface D1 
{ 
void method1(); //Abstract Method 
} 
interface D2 
{ 
void method2(); //Abstract Method 
} 
interface D3 
{ 
void method3(); //Abstract Method 
}
interface D4 
{ 
void method4(); //Abstract Method 
}

	public class Assignment41 implements D1,D2,D3,D4
	{ 

	public static void main(String[] args) 
	{ 
		Assignment41 a= new Assignment41();
		a.method1();
		a.method2();
		a.method3();
		a.method4();
	} 

	public void method2() 
	{ 
		 System.out.println("Method 2");
	} 
	public void method1() 
	{ 
   System.out.println("Method 1");
	} 
	public void method3() 
	{ 
		 System.out.println("Method 3");
	} 
	public void method4() 
	{ 
		 System.out.println("Method 4");
	} 
	} 

