package module2;

public class Test4 {
     
	
	void demo (int a)
	{
		System.out.println("It has Integer value");
	}
	
	
	void demo (String s,int b,char c)
	{
		System.out.println("It has Integer +String+char value");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Test4 d= new Test4();
		d.demo(10);
		d.demo("Vineeta", 25, 'A');
	}

}
