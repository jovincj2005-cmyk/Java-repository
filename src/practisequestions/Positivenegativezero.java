package practisequestions;

import java.util.Scanner;

public class Positivenegativezero {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int positive=0;
		int negative=0;
		int zero=0;
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number:");
		for(int i=1;i<=5;i++) {
		int n=sc.nextInt();
		if(n>0) {
			positive++;
		}
		else if(n<0) {
			negative++;
		}
		else {
			zero++;
		}
		}
		System.out.println("the number of positive numbers are:"+positive);
		System.out.println("the number of negative numbers are:"+negative);
		System.out.println("the number of zero numbers are:"+zero);
		

	}

}
