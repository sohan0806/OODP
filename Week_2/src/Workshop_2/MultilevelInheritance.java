package Workshop_2;
class Person {
	void displayInfo() {
		System.out.println("Displayed info");
	}
}
class Employee extends Person {
	void displayRole() {
		System.out.println("Displayed Role");
	}
	
}
class Manager extends Employee {
	void displayDepartment() {
		System.out.println("Department Displayed");
	}
}
public class MultilevelInheritance {

	public static void main(String[] args) {
		Manager M1 = new Manager();
		M1.displayInfo();
		M1.displayRole();
		M1.displayDepartment();
	}

}
