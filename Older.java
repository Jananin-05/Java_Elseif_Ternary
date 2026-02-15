import java.lang.*;
import java.util.Scanner;

class Older{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Age:");
		int age1=scan.nextInt();
		int age2=scan.nextInt();
		
		String s=(age1>age2)?"First is Older":"Second is Older";
		System.out.println(s);
	}
}