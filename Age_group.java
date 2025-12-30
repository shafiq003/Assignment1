package Assignment1;
import java.util.*;

public class Age_group {

	public static void main(String[] args) {
		Scanner scan = new Scanner(System.in);
		int age = scan.nextInt();
		
		if(age<13) {
			System.out.println("child");
		}
		else if(age<20) {
			System.out.println("Teenager");
		}
		else if(age<60) {
			System.out.println("Adult");
		}
		else {
			System.out.println("Senior Citizen");
		}
			
	}

}
