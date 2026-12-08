package Workshop_2;

interface Flyable {
	void fly();
}

class Bird implements Flyable {
	@Override
	public void fly() {
		System.out.println("Bird is flying");
	}
}

class Animal1 {
	void eat() {
		System.out.println("Animal is eating");
	}
}

class Eagle extends Animal1 implements Flyable {
	@Override
	public void fly() {
		System.out.println("Eagle is soaring high");
	}
}

public class HybridInheritance {
	public static void main(String[] args) {
		Eagle eagle = new Eagle();
		eagle.eat();
		eagle.fly();
	}
}