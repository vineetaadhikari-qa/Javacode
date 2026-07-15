package module1;

public class ArithmaticOperators2 {
	
	static int a=100; //Global variable
	static int b=200; //Global Variable
	static int c;
	

	
	static void add() //Your house
	{
		int a=100; //local variable
		int b=200;  //local variable
		int c=b+a;  //local variable
		System.out.println(c);
	}
	static void sub() // neighbour house
	{
		int a=100;  //local variable
		int b=200;  //local variable
		int c=b-a;  //local variable
		System.out.println(c);	
	}
	static void mul()
	{
		int a=100; //local variable
		int b=200; //local variable
		int c=b*a; //local variable
		System.out.println(c);
	}
	static void div()
	{
		int a=100; //local variable
		int b=200; //local variable
		int c=b/a; //local variable
		System.out.println(c);
	}
	static void mod()
	{
		int a=100;
		int b=200;
		int c=b%a;
		System.out.println(c);
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        add();
        sub();
        mul();
        div();
        mod();
        System.out.println(c);
    	
	
	}

}
