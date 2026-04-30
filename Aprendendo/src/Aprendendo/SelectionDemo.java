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
//		int i = 5;
//		int j = 0;
		
		//	if(i>6)
		//		j = 1;
		//	else
		//		j = 2;
		
//		j = i>6?1:2; // Equals if else // 0 = 5>6?j=1:j=2
		
//		System.out.println(j);
		
// Switch Case
		
//      if(n==1)
//      	System.out.println("One");
//  	else if(n==2)
//      	System.out.println("Two");
//  	else if(n==3)
//      	System.out.println("Three");
//  	else if(n==4)
//      	System.out.println("Four");
//  	else
//      	System.out.println("Five");

		int n = 6;
		
		switch (n) {
			case 1:
				System.out.println("One");
				break;
			case 2:
				System.out.println("Two");
				break;
			case 3:
				System.out.println("Three");
				break;
			case 4:
				System.out.println("Four");
				break;
			case 5:
				System.out.println("Five");
				break;
			default:
				System.out.println("No match");
				break;
			}
 
		String d = "abc";
		switch(d){
			case "abc":
				System.out.println("abc");
				break;
			case "pqr":
				System.out.println("pqr");
				break;
			default:
				System.out.println("No match");
				break;
			}

		char c = 'B';
		switch (c) {
		case 'A':
			System.out.println("A");
			break;
		case 'B':
			System.out.println("B");
			break;
		default:
			System.out.println("Nothing options");
			break;
  }


	}

}
