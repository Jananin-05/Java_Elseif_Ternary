import java.util.*;
import java.util.Scanner; 

class Income{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter your Salary:");
		int salary=scan.nextInt();

		if(salary>=50000){
			System.out.println("High Income");	
		}
		else if(salary>=30000 && salary<=49999){
			System.out.println("Medium Income");	
		}	
		else{
			System.out.println("Low Income");
		}
	}
}	