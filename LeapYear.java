import java.util.*;
import java.util.Scanner; 

class LeapYear{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%4==0){
			System.out.println("It is a Leap Year");	
		}
		else{
			System.out.println("It is Not a Leap Year");	
		}	
	}
}	