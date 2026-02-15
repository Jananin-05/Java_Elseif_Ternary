import java.lang.*;
import java.util.Scanner;

class Heavier{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the 1st Weight:");
		int w1=scan.nextInt();
		System.out.println("Enter the 2nd Weight:");
		int w2=scan.nextInt();
		
		String s=(w1>w2)?"First is Heavier":"Second is Heavier";
		System.out.println(s);
	}
}