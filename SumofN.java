package recursion;

//3. Develop a Java program to find the sum of 'n' numbers?

public class SumofN {
	public static void main(String[] args) {
		
		SumofN s = new SumofN();
		System.out.println(s.sum(5));
	}
	
	int sum(int n) {
		if(n==0) {
			return 0;
		}
		
		return n + sum(n-1);
	}
}
