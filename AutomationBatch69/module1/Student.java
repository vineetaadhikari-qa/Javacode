package module1;

//Write a program on Constructor overloading
// Assignment16
	
	public class Student {

	    Student() {
	        System.out.println("Default Constructor");
	    }

	    Student(int id) {
	        System.out.println("Student ID: " + id);
	    }

	    Student(String name) {
	        System.out.println("Student Name: " + name);
	    }

	    Student(int id, String name) {
	        System.out.println("Student ID: " + id);
	        System.out.println("Student Name: " + name);
	    }

	    public static void main(String[] args) {

	        Student s1 = new Student();
	        Student s2 = new Student(101);
	        Student s3 = new Student("Vineeta");
	        Student s4 = new Student(102, "Arayna");
	    }
	}
