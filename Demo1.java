import java.util.Scanner;

public class Demo1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner s1= new Scanner(System.in);
		System.out.println( "Please enter the value of a");
		int a= s1.nextInt();
		System.out.println("Please enter the value of b");
		int b= s1.nextInt();
		int c= a+b;
		System.out.println("Sum of a and b is :" +c);
		s1.close();

	}

	}

