//5. Develop a Java program to the sum of the digits of a number?

package recursion;

public class SumofDigits {

	public static void main(String[] args) {
		SumofDigits s = new SumofDigits();
		System.out.println(s.sum(123));
	}
	
	int sum(int n) {
		
		if(n==0) {
			return 0;
		}
		return n%10 + sum(n/10);
	}
}
