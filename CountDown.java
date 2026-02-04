package recursion;

//Develop a Java program to countDown(int n) the given number?

public class CountDown {
	
	public static void main(String[] args) {
		CountDown p = new CountDown();
		p.countDown(5);
	}
	
	void countDown(int n) {
		if(n==0) {
			return;
		}
		
		System.out.println(n);
		countDown(n-1);
	}
}
