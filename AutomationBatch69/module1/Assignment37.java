package module1;
//WAP to Demonstrate Abstract Class and Concrete Class
abstract class X2//I am exposing this Class 
{ 
abstract void login();//I am exposing this logic 
abstract void registartion();//I am exposing this logic 
} 
public class Assignment37 extends X2 {
 
	public static void main(String[] args) 
	{ 

	} 

	void login() //I am not exposing this logic 
	{ 
	System.out.println("real Logic of login will be here"); 
	} 
	void registartion() //I am not exposing this logic 
	{ 
	System.out.println("real Logic of registartion will be here"); 
	} 
	}

