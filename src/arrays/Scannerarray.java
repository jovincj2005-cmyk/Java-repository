package arrays;

import java.util.Scanner;

public class Scannerarray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int [][] marks=new int[2][3];
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the row and column:");
		for(int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
			marks[i][j]=sc.nextInt();
			}	
		}
		System.out.println("marks are:");
		for( int i=0;i<2;i++) {
			for(int j=0;j<3;j++) {
				System.out.println(marks[i][j]);
			}
		}
		

	}

}
