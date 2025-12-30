package Assignment1;
import java.util.*;


public class Password_length {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		System.out.println("Enter password");
		String pass = scan.nextLine();
		
		if(pass.length()<8) {
			System.out.println("Weak password");
		}
		else {
			System.out.println("strong password");
		}
		
		

	}

}
