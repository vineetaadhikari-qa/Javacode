package module1;
//WAP to demonstrate multiple-level inheritance.and show DIAMOND problem
class J3{
	void display() {
	System.out.println("A ");
} 

class J2 extends J3{
	
}


public class Assignment32 extends J2,J3{

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}
}


