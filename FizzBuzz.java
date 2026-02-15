import java.util.*;
import java.util.Scanner; 

class FizzBuzz{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%15==0){
			System.out.println("FizzBuzz");	
		}
		else{
			System.out.println("Not FizzBuzz");	
		}	
	}
}	