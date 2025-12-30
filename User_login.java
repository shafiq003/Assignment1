package Assignment1;
import java.util.*;

public class User_login {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		
		String user = scan.nextLine();
		int pass = scan.nextInt();
		
		String user1 = "shafiq";
		int pass1 = 123;
		
		if(user1.equals(user) && pass1 == pass) {
			System.out.println("Login Successful");
		}
		else {
			System.out.println("Invalid Credentials");
		}

	}

}
