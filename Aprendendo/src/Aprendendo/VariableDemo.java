package Aprendendo;

public class VariableDemo {
	public static void main(String args[]) {
		//int, float, double
		
		long l = 500000l;  // 8 bytes -> 64 bits
		int i = 5;  // 4 bytes -> 32 bits
		short s = 5;  // 2 bytes -> 16 bits
		byte b = 5; // 1 bytes -> 8 bits
		float f = 5.5f; 
		double d = 5.5;
		
		char c = 'A';
		c = 66;
		
		System.out.println(c);
		
		double d1 = 5; // implicit conversion
		int k = (int)5.5;  // type casting
		System.out.println(d1);
	}

}