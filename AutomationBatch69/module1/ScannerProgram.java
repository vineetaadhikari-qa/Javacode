package module1;
import java.util.Scanner;

public class ScannerProgram {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s1 =new Scanner(System.in);
		
		String name=s1.next();
		int age= s1.nextInt();
		float f1= s1.nextFloat();
		double d1= s1.nextDouble();
		boolean c2= s1.nextBoolean();
		byte s3= s1.nextByte();
		short d= s1.nextShort();
		long f= s1.nextLong();
		 s1.close();
		 
		 System.out.println("Please enter the value of A:");
          int a= s1.nextInt();
		 System.out.println("Please enter the value of B:");
          int b= s1.nextInt();
          
          int c=a+b;
          System.out.println("Sum of teo numbers->"+ c);
          s1.close();
	}

}
