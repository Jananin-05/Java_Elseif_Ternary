import java.util.*;
import java.util.Scanner; 

class Buzz{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%5==0){
			System.out.println("Buzz");	
		}
		else{
			System.out.println("Not Buzz");	
		}	
	}
}	