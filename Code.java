package myProjects;

import java.util.Scanner;

public class Person_Info_App {
	static Scanner userinput = new Scanner(System.in);
	public static void main (String[] args){  
		
		Person person = new Person();
		System.out.println("________Person Information________");
		System.out.print("First name: ");
		person.firstName = userinput.nextLine();
		System.out.print("Last name: ");
		person.lastName = userinput.nextLine();
		System.out.print("Gender: ");
		person.gender = userinput.nextLine();
		System.out.print("Age: ");
		person.age = userinput.nextInt();
		System.out.print("Weight (lbs): ");
		person.weight = userinput.nextDouble();
		System.out.print("Height (in): ");
		person.height = userinput.nextDouble();
		userinput.nextLine();
		System.out.print("Ethnic Group: ");
		person.ethnicGroup = userinput.nextLine();
		System.out.print("Religion: ");
		person.religion = userinput.nextLine();
		
		person.printInfo();
	}
	
}

class Person {
	
	String firstName;
	String lastName;
	String gender;
	int age;
	double weight;
	double height;
	String ethnicGroup;
	String religion;
	
	void printInfo() {
		System.out.println();
		System.out.println("========= Person Information =========");
		System.out.println("Full Name: " + firstName + " " + lastName);
		System.out.println("Gender " + gender);
		System.out.println("Age: " + age);
		System.out.println("Weight: " + weight + "lbs");
		System.out.println("Height: " + height + "in");
		System.out.println("Ethnic Group: " + ethnicGroup);
		System.out.println("Religion: " + religion);
		System.out.println("======================================");
	}
}
