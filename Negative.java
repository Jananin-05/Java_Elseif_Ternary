import java.lang.*;
import java.util.Scanner;

class Negative{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the Number:");
		int num=scan.nextInt();
		String s=(num<0)?"Negative":"Positive or Zero";
		System.out.println(s);
	}

}