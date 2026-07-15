package module1;

//write a program of constructor

public class Assignment7 {

	    // instance variables
	    int id;
	    String name;

	    // constructor
	    Assignment7(int i, String n) {
	        id = i;
	        name = n;
	    }

	    // method to display values
	    void display() {
	        System.out.println("Id: " + id);
	        System.out.println("Name: " + name);
	    }

	    // main method
	    public static void main(String[] args) {

	        // creating objects
	    	Assignment7 s1 = new Assignment7(101, "Vineeta");
	    	Assignment7 s2 = new Assignment7(102, "Arayna");

	        // calling method
	        s1.display();

	        System.out.println();

	        s2.display();
	    }
	}

