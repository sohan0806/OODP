package WORKSHOP1;

public class AreaOfTriangle {
	public static void main(String[] args) {
		int a = 2;
		
		int b = 3;
		int c = 4;
		
		double s = (a+b+c)/2;
		
		double A = Math.sqrt(s*(s-a)*(s-b)*(s-c));
		
		System.out.println("Area "+ A);
		
				
	}

}
