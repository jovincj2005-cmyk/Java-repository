package arrays;

import java.util.Scanner;

public class Arraymarks {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] marks=new int [6];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the marks:");
		for(int i=0;i<6;i++) {
			marks[i]=sc.nextInt();
			
		}
		for(int i=0;i<6;i++) {
			System.out.println(marks[i]);
		}
		

	}

}
