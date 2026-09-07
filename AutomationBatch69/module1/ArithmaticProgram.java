package module1;

public class ArithmaticProgram { //program to call static and non static variable inside static main method 
	
	int a=10;//instance variable
	static int b=20; //static global variable
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(b);
		ArithmaticProgram a1= new ArithmaticProgram(); //a1 is local variable
		System.out.println(a1.a);

	}

}
