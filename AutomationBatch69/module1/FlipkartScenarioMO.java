package module1;

public class FlipkartScenarioMO {
	
	public static void main()
	{
		System.out.println("Static Method 1");
	}
	public static void main(int a)
	{
		System.out.println("Static Method 2");
	}
	public static void main(double a)
	{
		System.out.println("Static Method 3");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		main(3.14);
		main(96);
		main();

	}

}
