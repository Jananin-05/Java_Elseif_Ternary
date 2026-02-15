import java.lang.*;
import java.util.Scanner;

class Smaller{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		int a1=scan.nextInt();
		int a2=scan.nextInt();
		String s=(a1<a2)?"First is Smaller":"Second is Smaller";
		System.out.println(s);
	}

}