package module1;

public class Assignment4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		  char gender = 'M';   // 'M' for male, 'F' for female
	        int age = 10;        // change age as needed

	        if (gender == 'F') {
	            System.out.println("Ticket is FREE for female passengers.");
	        } 
	        else if (gender == 'M') {

	            // Nested if-else
	            if (age >= 60) {
	                System.out.println("Senior citizen fare is 40.");
	            } 
	            else {
	                if (age > 12) {
	                    System.out.println("Adult fare is 60.");
	                } 
	                else {
	                    if (age > 3) {
	                        System.out.println("Child fare is 30.");
	                    } 
	                    else {
	                        System.out.println("Infant - No charge.");
	                    }
	                }
	            }
	        } 
	        else {
	            System.out.println("Invalid input.");
	        }
	    }
	}

