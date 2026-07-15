package module1;
//WAP on avoiding Method overriding
class L5 
{ 
final void login() //This method is not getting Overridden 
{ 
System.out.println("Login with Email id"); 
} 
} 
public class Assignment36 extends L5 {

	void login_Withmobileno() 
	{ 
	System.out.println("Login with Mobile No"); 
	} 
	public static void main(String[] args) 
	{ 
	Assignment36 A1=new Assignment36(); 
	A1.login(); 

	} 
}
