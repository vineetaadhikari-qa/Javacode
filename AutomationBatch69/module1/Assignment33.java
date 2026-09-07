package module1;

	class L2
	{
	void login() //This method is Overridden
	{
	System.out.println("Login with Email id");
	}
	}
	public class Assignment33 extends L2
	{
	void login()
	{
	System.out.println("Login with Mobile No");
	}
	public static void main(String[] args) 
	{
	Assignment33 A1=new Assignment33();
	A1.login();

	}
	}
	

