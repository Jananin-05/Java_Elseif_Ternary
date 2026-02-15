import java.util.*;
import java.util.Scanner; 

class Wish{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the Time:");
		int time=scan.nextInt();

		if(time<12){
			System.out.println("Good Morning");	
		}		
		else if(time>=12 && time<=17){
			System.out.println("Good Afternoon");	
		}
		else if(time>18 && time<=21){
			System.out.println("Good Evening");	
		}		
		else{
			System.out.println("Good Night");	
		}	
	}
}	