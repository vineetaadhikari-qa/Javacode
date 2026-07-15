package module1;
//WAP to check if IIB,SIB,MM and Cons be presnt in a single program? and findout the order of exe?
public class Assignment46 {

	static //SIB 
	{ 
	System.out.println("Static Initilization Block "); 
	} 
	static //SIB 
	{ 
	System.out.println("Static Initilization Block 2"); 
	} 
	{ //IIB 
	System.out.println("Instance Initilization Block"); 
	} 
	{ //IIB 
	System.out.println("Instance Initilization Block 2"); 
	} 
	Assignment46() 
	{ 
	System.out.println("Constructor"); 
	} 
	Assignment46(int a) 
	{ 
	System.out.println("Constructor 2"); 
	} 
	public static void main(String[] args) //MAIN METHOD 
	{ 
	System.out.println("Main Method"); 
	new Assignment46(); 
	new Assignment46(100); 

	} 
	}

