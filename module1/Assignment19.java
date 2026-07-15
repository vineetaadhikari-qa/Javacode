package module1;

//Write a program on multiple If  else block statement
public class Assignment19
{
        public static void main(String[] args) 
        {
                int a=10;
                int b=20;
                int c=30;
                if(a<b)//true
                {
                        System.out.println("Line 1");
                        if(b<c)
                        {
                                System.out.println("Line 2");
                        }
                        else
                        {
                                System.out.println("Line 3");
                        }
                }
                else
                {
                        System.out.println("Line 4");
                        //Any conditional statement can be written here

                }
        }
}