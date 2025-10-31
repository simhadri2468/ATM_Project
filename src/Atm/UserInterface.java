package Atm;

import java.util.Scanner;

public class UserInterface {
	private static int status;

	public static void main(String[] args) {
		AtmOperationImpl impl=new AtmOperationImpl();
		Scanner s=new Scanner(System.in);
		int atmnumber=123456;
		int atmpin=123;
		System.err.println("Welcome TO ATM Machne");
		System.out.println("Enter the ATM Number:");
		int atmnum=s.nextInt();
		System.out.println("Enter the ATM Pin:");
		int atmpin1=s.nextInt();
		if(atmnumber==atmnum && atmpin1==atmpin1)
			while(true)
			{
		{
		System.out.println("1. ViewAvaliable \n 2.withdrawAmount\n 3.depositeAmount\n 4.viewstatement\n 5.exit");
		System.out.println("Enter the choice:");
		int ch=s.nextInt();
		if(ch==1)
		{
			impl.viewBalance();
		}
		else if(ch==2)
		{
			System.out.println("Enter the amount to Withdraw");
			double withdrawamount=s.nextDouble();
			impl.withdrawAmount(withdrawamount);
		}
		else if(ch==3)
		{
			System.out.println("Enter the Deposite Amount:");
			double depositeAmount=s.nextDouble();
			impl.depositeAmount(depositeAmount);
			
		}
		else if(ch==4)
		{
			impl.viewMiniStatement();
		}

		else if(ch==5)
		{
			System.out.println("Collect Your ATM card \n Thank You");
			System.exit(status);
			
		}
			
		
		}
			}
		else
		{
			System.out.println("Incorrect ATM Number Or ATM Pin");
			
		}
			
			

	}

}
