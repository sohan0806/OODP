package Workshop_2;

class Vehicle {
	void start() {
		System.out.println("Vehicle started.");
	}
}

class Car extends Vehicle {
	@Override
	void start() {
		System.out.println("Car started.");
	}
}

public class SingleInheritance {
	public static void main(String[] args) {
		Car myCar = new Car();
		myCar.start();
	}
}