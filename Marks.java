import java.lang.*;
import java.util.Scanner;

class Marks{
	public static void main(String args[]){
		Scanner scan=new Scanner(System.in);
		System.out.println("Enter Your Mark:");
		int mark=scan.nextInt();
		
		String s=(mark>34)?"Passed":"Failed";
		System.out.println(s);
	}
}