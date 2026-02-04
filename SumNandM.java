package recursion;

//4. Develop a Java program to find th	e sum between 'n' and 'm'?

public class SumNandM {

	public static void main(String[] args) {
		SumNandM s = new SumNandM();
		System.out.println(s.sum(5,10));
	}
	
	int sum(int n, int m) {
		
		if(n>m) {
		   return 0;
		}
		return n + sum(n+1,m);
	}

}
