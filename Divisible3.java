import java.util.*;
import java.util.Scanner; 

class Divisible3{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%3==0){
			System.out.println("Number is divisible by 3");	
		}
		else{
			System.out.println("Number is not divisible by 3");	
		}	
	}
}	