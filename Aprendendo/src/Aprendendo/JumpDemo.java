package Aprendendo;

public class JumpDemo {

	public static void main(String[] args) {
		// break, continue
		
		for(int i = 1; i <= 10; i++) {
			if(i > 5) {
				//continue; // pull and continue.
				break; // stop operation
			}
			
			System.out.println("value is " + i);
		}

	}

}
