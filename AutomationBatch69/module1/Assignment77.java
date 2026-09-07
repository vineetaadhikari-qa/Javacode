package module1;

//Palindrome

public class Assignment77 {

		public static void main(String[] args) {
			// TODO Auto-generated method stub
			
			String a= "MOM";
		 String output = "";
			
			for (int i=a.length()-1; i>=0; i--)
			{
	  char c1= a.charAt(i);
	  output=output + c1;
			}
	  System.out.println ("Input is --" +a );
	  System.out.println("Output is --  " +output);
			
			  
			  if (a.equals (output)==true)
			  {
		  System.out.println("Yes it is a Palindrome");
			  }
	  
	     else
			  {
	    	 System.out.println("It is not a palindrome");
			  }
		}

		}


