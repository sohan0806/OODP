package Workshop_2;

class Vehicle1 {
	void start() {
		System.out.println("Vehicle started");
	}
}

class Car1 extends Vehicle1 {
	@Override
	void start() {
		super.start();
		System.out.println("Car started");
	}
}

public class SuperMethodDemo {
	public static void main(String[] args) {
		Car1 car = new Car1();
		car.start();
	}
}