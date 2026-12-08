package WORKSHOP1;
import java.util.Scanner;


public class SimpleInterest {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter Principal amount:");
		double principal = sc.nextDouble();
		
		System.out.println("Enter rate of interest:");
		double interest= sc.nextDouble();
		
		System.out.println("Enter time period:");
		double time= sc.nextDouble();
		
		double netInterest = (principal * time * interest)/100;
		
		System.out.println("Net interest is "+ netInterest);
	}

}
