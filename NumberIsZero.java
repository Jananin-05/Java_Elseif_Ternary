import java.util.*;
import java.util.Scanner; 

class NumberIsZero{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%10==0){
			System.out.println("The Last digit of a number is 0");	
		}
		else{
			System.out.println("The Last digit of a number is Not a 0");	
		}	
	}
}	