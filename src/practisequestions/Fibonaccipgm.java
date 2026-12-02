package practisequestions;

import java.util.Scanner;

public class Fibonaccipgm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the number of terms:");
		int n=sc.nextInt();
		int a=0,b=1,c;
		for(int i=1;i<=n;i++) {
			c=a+b;
			a=b;
			b=c;
			System.out.println(a+"");
		}

	}

}
