package module1;

//Write a program on global variable and local variable
public class Assignment8 {

	    // Global variable / Instance variable
	    int a = 10;

	    void display() {

	        // Local variable
	        int b = 20;

	        System.out.println("Global Variable a = " + a);
	        System.out.println("Local Variable b = " + b);
	    }

	    public static void main(String[] args) {

	        Assignment8 d = new Assignment8();

	        d.display();
	    }
	}

