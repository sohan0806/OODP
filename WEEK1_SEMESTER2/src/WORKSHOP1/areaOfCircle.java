package WORKSHOP1;

import java.util.Scanner;

public class areaOfCircle {
	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the radius of the circle: ");
        double r = scanner.nextDouble();

        double area = Math.PI * r * r;
        System.out.println("Area of the circle: " + area);

    }

}
