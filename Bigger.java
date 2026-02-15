import java.lang.*;
import java.util.Scanner;

class Bigger{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		int a1=scan.nextInt();
		int a2=scan.nextInt();
		String s=(a1>a2)?"First is Bigger":"Second is Bigger";
		System.out.println(s);
	}

}