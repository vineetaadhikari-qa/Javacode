package module1;
//WAP to Demonstrate Abstraction Using Interface and Abstract Class

interface T1 
{ 
void k1(); 
}//100% 
abstract class J121 implements T1 
{ 
static void m1() 
{ 
System.out.println("I am exposing this logic"); 
} 
void m2() 
{ 
System.out.println("I am exposing this logic"); 
} 
abstract void m3(); 
}//33% 
public class Assignment40 extends J121  {

	public static void main(String[] args) 
	{ 
		 Assignment40 a1=new  Assignment40();
		 a1.m2();
		}

	public void k1() 
	{ 
	System.out.println("Real Logic will be here"); 
	} 
	void m3() 
	{ 
	System.out.println("Real Logic will be here"); 
	} 
	
}