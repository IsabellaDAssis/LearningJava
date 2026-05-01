package Aprendendo;

class Casio {
	
	int num1, num2;
	String operation;
	
	public Casio() {
		num1 = 0;
		num2 = 0;
		operation = "Nothing";
	}
	
	public Casio(int i) {
		num1 = i;
		num2 = 0;
		operation = "Nothing";
	}
	
	public Casio(int i, int j) {
		num1 = i;
		num2 = j;
		operation = "Nothing";
	}
	
	public Casio(int i, int j, String op) {
		num1 = i;
		num2 = j;
		operation = op;
	}
	
	
	// Overload and polymorphism
//	public void add(int i, int j) {
//		System.out.println(i + j);
//	}
	
//	public void add(int p, int q, int r) {
//		System.out.println(p + q + r);
//	}
	
//	public void add(double i, double j) {
//		System.out.println(i + j);
//	}
	
}

public class MethodOverloadingDemo {

	public static void main(String[] args) {

		Casio obj = new Casio(4,5,"Add");
		
//		obj.add(2, 3);
//		obj.add(1, 2, 3);
//		obj.add(4.5, 3.8);

		
		
		
	}

}
 