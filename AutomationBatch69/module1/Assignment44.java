package module1;
//Access Specifier for Interface
// Interface
interface ProgrammingLanguages
{
    int java = 100;
    int python = 100;
    int ruby = 100;
    int dotnet = 100;

    void display();
}

// Implementing class
public class Assignment44 implements ProgrammingLanguages
{
    // Implementing the interface method
    public void display()
    {
        System.out.println("Java = " + java);
        System.out.println("Python = " + python);
        System.out.println("Ruby = " + ruby);
        System.out.println("DotNet = " + dotnet);
    }

    public static void main(String[] args)
    {
        Assignment44 a1 = new Assignment44();
        a1.display();
    }
}