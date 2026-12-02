package object;

import java.util.Scanner;
interface  Banking{
	public void accountDetails();
	public void withdraw();
	public void deposit();
	public void balance();

	class Sbi implements Banking
	{
		
		Scanner sc=new Scanner(System.in);
		int balance=100000;
		int accnum;
		String accholdername;
		int withdraw;
		int deposit;
		String bankname="SBI";

		@Override
		public void accountDetails() {
			accnum=sc.nextInt();
			accholdername=sc.next();
			System.out.println("Your account details:"+accnum+accholdername+bankname+balance);
		
			
		}
		
		@Override
		public void balance() {
			System.out.println("your balance is:"+balance);
			
		}
		@Override
		public void withdraw() {
			System.out.println("enter your withdrawal amount:");
			withdraw=sc.nextInt();
			withdraw=withdraw-balance;
			
		}

		@Override
		public void deposit() {
			System.out.println("enter your deposit amount:");
			deposit=sc.nextInt();
			deposit=deposit+balance;
		}
}

public class Bankapplicationtask {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Sbi s=new Sbi();
		s.accountDetails();
		s.balance();
		s.withdraw();
		s.deposit();
	
		
	}

	}
}


