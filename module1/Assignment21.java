package module1;
//WAP to Demonstrate Methods of the Scanner Class
import java.util.Scanner;

public class Assignment21 {
	
  public static void main(String[] args)
	        {
	  Scanner sc = new Scanner(System.in);

      System.out.println("Enter an integer:");
      int a = sc.nextInt();

      System.out.println("Enter a decimal number:");
      double b = sc.nextDouble();

      System.out.println("Enter a single word:");
      String word = sc.next();

      sc.nextLine(); // Consume the leftover newline

      System.out.println("Enter a full sentence:");
      String sentence = sc.nextLine();

      System.out.println("Enter true or false:");
      boolean flag = sc.nextBoolean();

      System.out.println("\n----- Output -----");
      System.out.println("Integer: " + a);
      System.out.println("Double: " + b);
      System.out.println("Word: " + word);
      System.out.println("Sentence: " + sentence);
      System.out.println("Boolean: " + flag);

      sc.close();
	        }
}
	

