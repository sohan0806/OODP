package WORKSHOP1;
import java.util.Scanner;

public class InputByUser {
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the length of one side of the square: ");
        double side = sc.nextDouble();

        double area = side * side;
        System.out.println("Area of the square: " + area);

  
    }

}
