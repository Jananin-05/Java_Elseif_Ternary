import java.lang.*;
import java.util.Scanner;

class Voting{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Age:");
		int age=scan.nextInt();
		
		String s=(age>17)?"Eligible":"Not Eligible";
		System.out.println(s);
	}
}