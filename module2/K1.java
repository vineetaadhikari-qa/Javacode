package module2; //Multi level inheritance
class K3
{
	static void amethod()
	{
		System.out.println(" A method output");
	}
}
class K2 extends K3
{
	static void bmethod()
	{
		System.out.println("B metod output");
	}
}

public class K1 extends K2{
	 static void cmethod()
	 {
		 System.out.println("C metod output");
	 }

	public static void main(String[] args) {

	}

}
