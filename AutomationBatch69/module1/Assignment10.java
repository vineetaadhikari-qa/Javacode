package module1;

//HOw to update the Global variable?
public class Assignment10 {

	    // Global variable
	    int a = 20;

	    void update() {

	        System.out.println("Before update: " + a);

	        // updating global variable
	        a = 60;

	        System.out.println("After update: " + a);
	    }

	    public static void main(String[] args) {

	    	Assignment10 d = new Assignment10();

	        d.update();
	    }
	}
