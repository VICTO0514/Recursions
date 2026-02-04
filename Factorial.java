//8. Develop a Java program to find the factorial of a given number?

package recursion;

public class Factorial {

	public static void main(String[] args) {
		Factorial f = new Factorial();
		System.out.println(f.factorial(5));
	}
	
	int factorial(int n) {
		
		if(n==0) {
			return 0;
		}
		
		return n + factorial(n-1);
	}

}
