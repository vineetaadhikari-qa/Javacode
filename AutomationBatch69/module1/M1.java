package module1;

//Assignment3-Call Static Methods inside the main method
 
		class M1 {

		    // Method 1
		    static void Add(int a, int b) {
		        System.out.println("Addition of int and int: " + (a + b));
		    }

		    // Method 2
		    static void Add(double a, int b) {
		        System.out.println("Addition of double and int: " + (a + b));
		    }

		    // Method 3
		    static void Add(int a, double b) {
		        System.out.println("Addition of int and double: " + (a + b));
		    }

		    // Method 4
		    static void Add(double a, double b) {
		        System.out.println("Addition of double and double: " + (a + b));
		    }

		    public static void main(String[] args) {

		        Add(10, 20);

		        Add(10.5, 20);

		        Add(15, 25.5);

		        Add(12.5, 7.5);
		    }
		}

