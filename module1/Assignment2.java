package module1;
import java.util.Scanner;

public class Assignment2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		//Triangle Area
		//double area= 0.5*b*h
				
	    Scanner s1 = new Scanner (System.in);
		System.out.println("Enter the value of b");
		double b =s1.nextDouble();
		System.out.println("Enter the value of h");
		double h =s1.nextDouble();
		System.out.println("Area of triangle is: ");
		double area= (0.5*b*h);
		System.out.println(area);
			
		//Triangle circumference
		//double circumference= a1+b1+c1
		
			System.out.println("Enter the value of a1");
			double a1 =s1.nextDouble();
			System.out.println("Enter the value of b1");
			double b1 =s1.nextDouble();
			System.out.println("Enter the value of c1");
			double c1 =s1.nextDouble();
			System.out.println("Circumference of triangle is: ");
			double circumference= (a1+b1+c1);
			System.out.println(circumference);
			
			
			//Square area
			//double square area= e*e
			
			System.out.println("Enter the value of e");
			double e =s1.nextDouble();
			System.out.println("Area of square is: ");
			double squarearea= (e*e);
			System.out.println(squarearea);
				
			
	   //Square Circumference 
	   //	double circumference= 4*d
			
			System.out.println("Enter the value of d");
			double d =s1.nextDouble();
			System.out.println("Circumference of square is: ");
			double squarecircumference= (4*d);
			System.out.println(squarecircumference);
			
			
	       //Rectangle Area 
           //double area=l*b
			
			System.out.println("Enter the value of l");
			double l =s1.nextDouble();
			System.out.println("Enter the value of br");
			double br =s1.nextDouble();
			System.out.println("Area of rectangle is: ");
			double rectanglearea= (l*br);
			System.out.println(rectanglearea);	
			
			//Rectangle Circumference
			//double circumference= 2(l+b)
			
			System.out.println("Enter the value of ln");
			double ln =s1.nextDouble();
			System.out.println("Enter the value of brth");
			double brth =s1.nextDouble();
			System.out.println("Circumference of rectangle is: ");
			double rectanglecircumference= (ln*brth);
			System.out.println(rectanglecircumference);	
			s1.close(); 
			
	}

}
