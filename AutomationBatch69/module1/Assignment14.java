package module1;

//Write a program on method overloading with 4static method add
public class Assignment14 {
	

	    static void add(int a, int b) {
	        System.out.println("Addition of two integers: " + (a + b));
	    }

	    static void add(double a, int b) {
	        System.out.println("Addition of double and int: " + (a + b));
	    }

	    static void add(int a, double b) {
	        System.out.println("Addition of int and double: " + (a + b));
	    }

	    static void add(double a, double b) {
	        System.out.println("Addition of two doubles: " + (a + b));
	    }

	    public static void main(String[] args) {

	        add(10, 20);
	        add(10.5, 20);
	        add(10, 20.5);
	        add(10.5, 20.5);
	    }
	}


