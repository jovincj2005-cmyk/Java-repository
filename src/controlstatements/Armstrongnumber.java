package controlstatements;

import java.util.Scanner;

public class Armstrongnumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int a=sc.nextInt();
		int temp=a;
		
		int sum=0;
		int rem;
		while(a>0) //153>0 15>0 1>0 0>0
		
		{
			rem=a%10;//153%10=3  15%10=5  1%10=1
			sum=sum+rem*rem*rem;//0+27=27+5*5*5=152 152+1*1*1=153
			a=a/10;//153/10=15  15/10  1/10
		}
		if(temp==sum) {
			System.out.println("enterd number is armstrong number");
			
		}
		else {
			System.out.println("not an armstrong number");
		}

	}

}
