package controlstatements;

import java.util.Scanner;

public class Scannerreverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter a number:");
		int n=sc.nextInt();
		int num;
		int rev=0;
		while(n>0) {
			num=n%10;
			rev=rev*10+num;
			n=n/10;
		}
		System.out.println(rev);
	}

}
