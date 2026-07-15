package module1;
//Write a program using the concepts of arrayToString() and split()
import java.util.Arrays; 

public class Assignment48 {

	public static void main(String[] args) 
	{ 
	String a="my name is Ram"; 

	String [] answer= a.split(" "); 
	char [] c1=a.toCharArray(); 

	System.out.println(Arrays.toString(answer)); 
	System.out.println(Arrays.toString(c1)); 
	String [] answer2= a.split(" ", 3); 
	System.out.println(Arrays.toString(answer2)); 


	} 
	}

