package stringmethods;

import java.util.Scanner;

public class Vowelcountstring {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the word");
		String a=sc.next();
		char [] arr=a.toCharArray();
		int vowelcount=0;
		for(char temp:arr) {
			if(temp=='a'|| temp=='e'|| temp=='i'|| temp=='o'|| temp=='u') {
				vowelcount++;
			}
			
		}
		System.out.println("the vowelcount of entered string is:"+vowelcount);

	}

}
