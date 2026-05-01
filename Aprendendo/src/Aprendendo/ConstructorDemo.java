package Aprendendo;

class A{
	int i;
	float f;
	
	// Overload
	public A() {
		i = 5;
		f = 5.5f;
		System.out.println("Hi");
	}
	
	public A(int k) {
		i = k;
		System.out.println("Hello");
	}
}
public class ConstructorDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		A obj = new A(8); // Constructor
		
		System.out.println(obj.i);
	} 

}
 