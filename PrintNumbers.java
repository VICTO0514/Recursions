//1. Develop a Java program to print the numbers from 1 to 'n'.

package recursion;

public class PrintNumbers {
	
	public static void main(String[] args) {
		
		PrintNumbers p = new PrintNumbers();
		p.print(5);
	}
		
	       void print(int n) {
			
			if(n==0) {
				return;
			}
			
			print(n-1);
			System.out.println(n);
		}
}
