import java.util.*;
import java.util.Scanner; 

class Grade
{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter your Mark:");
		int m=scan.nextInt();

		if(m>=90 && m<=100){
			System.out.println("Grade A");	
		}
		else if(m>=75 && m<=89){
			System.out.println("Grade B");	
		}
		else if(m>=60 && m<=74){
			System.out.println("Grade C");	
		}	
		else{
			System.out.println("Fail");
		}
	}
}	