//7. Develop a Java program to find the fibonacci series of 'n' terms?

package recursion;

public class FibonacciSeries {

	public static void main(String[] args) {
		
		FibonacciSeries f = new FibonacciSeries();
		f.fibonacci(0, 1, 5);
	}
	
	void fibonacci(int a, int b, int n) {
		
		if(n==0) {
			return;
		}

		System.out.println(a);
		fibonacci(b, a+b, n-1);
	}
}
