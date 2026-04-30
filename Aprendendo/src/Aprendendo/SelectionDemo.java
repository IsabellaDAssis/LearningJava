package Aprendendo;

public class SelectionDemo {

	public static void main(String[] args) {
//		int n = 0;
//		
//		if(n%2 == 0) 
//			System.out.println("Even(Par) " + n%2); 
//		else
//			System.out.println("Odd(Impar) " + n%2);

// If and else operator		
//		int m = 1;
//		
//		if(m == 0) {
//			System.out.println("Nothing");
//			System.out.println("Bye");
//		} else if(m%2 == 0) {
//			System.out.println("Even");
//		} else {
//			System.out.println("Odd");
//		}
		
// Ternary operator
// ?: -> condition?expr1:expr2
		int i = 5;
		int j = 0;
		
		//	if(i>6)
		//		j = 1;
		//	else
		//		j = 2;
		
		j = i>6?1:2; // Equals if else // 0 = 5>6?j=1:j=2
		
		System.out.println(j);


	}

}
