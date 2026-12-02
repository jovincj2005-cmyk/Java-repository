package practisequestions;

import java.util.Scanner;

public class Average {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter 10 integers:");
		double avg;
		int num,sum=0;
		for(int i=1;i<=10;i++) {
			num=sc.nextInt();
			sum=num+sum;	
		}
		avg=sum/10;
		System.out.println("average="+avg);

	}

}
