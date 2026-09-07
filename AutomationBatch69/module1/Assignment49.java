package module1;

import java.util.Arrays;

//WAP to count the number of alphabets, numeric,special characters and space present in the given String
public class Assignment49 {
	
	static int numberOfAlpha=0;
	static int numberOfDigit=0;
	static int numberOfSpace=0;
	static int numberOfSpecial=0;

	public static void main(String[] args) 
	{
	String a="k v no 2 ^%$";

	char c []= a.toCharArray();

	System.out.println(Arrays.toString(c));
	for(int i=0;i<c.length;i++)
	{
	boolean b1=Character.isAlphabetic(c[i]);
	if(b1)
	{
	numberOfAlpha++;//0->1->2
	}

	boolean b2=Character.isDigit(c[i]);
	if(b2)
	{
	numberOfDigit++;//0->1->2
	}
	boolean b3=Character.isWhitespace(c[i]);
	if(b3)
	{
	numberOfSpace++;//0->1->2
	}
	} 
	System.out.println("Count of Alpahbets ->"+numberOfAlpha);
	System.out.println("Count of Numeric ->"+numberOfDigit);
	System.out.println("Count of Space ->"+numberOfSpace);

	numberOfSpecial=a.length()-(numberOfAlpha+numberOfDigit+numberOfSpace);
	System.out.println("Count of Special ->"+numberOfSpecial);

	}
	}
