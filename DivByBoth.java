import java.util.*;
import java.util.Scanner; 

class DivByBoth{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the number:");
		int num=scan.nextInt();

		if(num%2==0 && num%3==0){
			System.out.println("The Number is Divisible by both 2 and 3");	
		}
		else{
			System.out.println("The Number is not divisible by both 2 and 3");	
		}	
	}
}	