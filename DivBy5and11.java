import java.util.*;
import java.util.Scanner; 

class DivBy5and11{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the Number:");
		int n=scan.nextInt();

		if(n%5==0 && n%11==0){
			System.out.println("Divisible by Both");	
		}
		else if(n%5==0){
			System.out.println("Divisible by 5");	
		}
		else if(n%11==0){
			System.out.println("Divisible by 11");	
		}	
		else{
			System.out.println("Not Divisible by 5 or 11");
		}
	}
}	