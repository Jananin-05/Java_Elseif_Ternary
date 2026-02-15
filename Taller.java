import java.lang.*;
import java.util.Scanner;

class Taller{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Height:");
		int h1=scan.nextInt();
		int h2=scan.nextInt();
		
		String s=(h1>h2)?"First is Taller":"Second is Taller";
		System.out.println(s);
	}
}