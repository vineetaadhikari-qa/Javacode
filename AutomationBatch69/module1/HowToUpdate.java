package module1;

public class HowToUpdate {
	
	static int b=90;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		b=8; //this is how you update the global variable
		
   int a=100;
  System.out.println(a);
   a=90; //This is how to update the local variable
   System.out.println(a);
   System.out.println(a*b); //now the answer is 90*8=720
	}

}
