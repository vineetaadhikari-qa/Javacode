package module1;

public class MethodOverloading {

	static void login(long mobile)
	{
		System.out.println("Login with mobile no");
	}
	
	static void login(String email)
	{
		System.out.println("Login with Email id");
	}

	/*Void login(long mobile)
	{
		System.out.println("Login with mobile no");
	}
	
	void login(String email)
	{
		System.out.println("Login with Email id");
	} */

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		login("stbymkt@gmail.com");
		login(9650697574l);
		MethodOverloading m1= new MethodOverloading ();
		m1.login("stbymkt@gmail.com");
		m1.login(9650697574l);
}
	}
