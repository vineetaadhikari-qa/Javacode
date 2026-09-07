package module1;

//How to access the static global variable of a different class?
	class A {

	    // static global variable
	    static int a = 100;
	}

	public class Assignment11 {

	    public static void main(String[] args) {

	        // accessing static variable of another class
	        System.out.println(A.a);
	    }
	}
