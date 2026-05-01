package Aprendendo;

class Calc {
	int i, j, result;
	
	void setdados(int i, int j) {
		this.i = i; // Current Object
		this.j = j;
	}
	
	int math() {
		return i + j;
	}
}

public class ObjectDemo {

	public static void main(String[] args) {
		
		Calc obj = new Calc();  // Knows something and does something
		obj.setdados(2, 2);
		obj.math();
		
		System.out.print(obj.math());

	}

}
