import java.util.*;
import java.util.Scanner; 

class Equal{
	public static void main(String[] args){
		Scanner scan=new Scanner(System.in);

		System.out.println("Enter the 1st Number:");
		int n1=scan.nextInt();
		System.out.println("Enter the 2nd Number:");
		int n2=scan.nextInt();
		System.out.println("Enter the 3rd Number:");
		int n3=scan.nextInt();

		if(int n1 && n2 && n3){
			System.out.println("All are Equal");	
		}
		else if(int n1 || n2 || n3){
			System.out.println("Two numbers are Equal");	
		}	
		else{
			System.out.println("All are Different");
		}
	}
}	