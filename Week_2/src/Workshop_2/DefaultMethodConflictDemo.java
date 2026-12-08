package Workshop_2;

interface A {
	default void show() {
		System.out.println("Show from Interface A");
	}
}

interface B {
	default void show() {
		System.out.println("Show from Interface B");
	}
}

class C implements A, B {
	@Override
	public void show() {
		A.super.show();
		B.super.show();
	}
}

public class DefaultMethodConflictDemo {
	public static void main(String[] args) {
		C obj = new C();
		obj.show();
	}
}
