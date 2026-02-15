import java.lang.*;
import java.util.Scanner;

class Positive{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter the Number:");
		int num=scan.nextInt();
		String s=(num>0)?"Positive":"Negative or Zero";
		System.out.println(s);
	}

}