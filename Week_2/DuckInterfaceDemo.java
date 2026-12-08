package Workshop_2;

interface Swimable {
	void swim();
}

interface Flyable1 {
	void fly();
}

class Duck implements Swimable, Flyable1 {
	@Override
	public void swim() {
		System.out.println("Duck is swimming");
	}

	@Override
	public void fly() {
		System.out.println("Duck is flying");
	}
}

public class DuckInterfaceDemo {
	public static void main(String[] args) {
		Duck duck = new Duck();
		duck.swim();
		duck.fly();
	}
}