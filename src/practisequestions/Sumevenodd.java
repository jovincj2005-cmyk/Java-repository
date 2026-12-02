package practisequestions;

import java.util.Scanner;

public class Sumevenodd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int sumeven=0;
		int sumodd=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		for(int i=1;i<=5;i++) {
			int n=sc.nextInt();
			if(n%2==0) {
				sumeven=sumeven+n;
			}
			else {
				sumodd=sumodd+n;
			}
		}
		System.out.println("sum of even numbers:"+sumeven);
		System.out.println("sum of odd numbers:"+sumodd);
		
		}
	
		

	}


