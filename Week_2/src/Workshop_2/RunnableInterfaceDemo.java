package Workshop_2;

interface Runnable {
	void run();
}

class Car2 implements Runnable {
	@Override
	public void run() {
		System.out.println("Car is running.");
	}
}

public class RunnableInterfaceDemo {
	public static void main(String[] args) {
		Car2 car = new Car2();
		car.run();
	}
}