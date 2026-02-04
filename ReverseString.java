//6. Develop a Java program to reverse a string without using string inbuilt function?

package recursion;

public class ReverseString {

	public static void main(String[] args) {
		ReverseString r = new ReverseString();
		System.out.println(r.reverse("victoria"));
	}
	
	String reverse(String str) {
		
		int len = str.length();
		
		if(len==0) {
			return "";
		}
		
		return reverse(str.substring(1)) + str.charAt(0) ;
	}

}
