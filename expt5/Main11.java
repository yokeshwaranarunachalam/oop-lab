package expt5;
import java.util.Scanner;
interface banking{
	void deposit(double amuont);
	void withdraw(double amount);
}
public class Main11 implements banking{
	public static double balance;
	public void deposit(double depositeAmount) {
		if(depositeAmount<=0) {
			System.out.println("Invalid deposit amount");	
			return;
		}
		balance= balance +  depositeAmount;
		printbalance("Balance = ");
	}
	public void withdraw(double WithdrawAmount) {
		if(WithdrawAmount <=0) {
			System.out.println("Invalid withdraw amount");
			return;
		}
		if(WithdrawAmount>balance) {
			System.out.println("Insufficient balance");
			return;
		}
		balance = balance - WithdrawAmount;
		printbalance("Withdraw successful, Balance = ");
	}
	public void printbalance(String S) {
		if (balance % 1 == 0) {
            System.out.printf("%s%.0f%n",S, balance);
        } else {
            System.out.printf("%s%.2f%n",S, balance);
        }
	}
	public static void main(String[] args) {
		banking M=new Main11();
		Scanner sc=new Scanner(System.in);
		System.out.print("Inital Balance = ");
		balance=sc.nextDouble();
		System.out.println("Menu");
		System.out.println("1.Deposit");
		System.out.println("2.Withdraw");
		System.out.println("3.Exit");
		while(true) {
			System.out.print("\nEnter your choice:");
			int choice=sc.nextInt();
			if(choice == 1) {
				System.out.print("Amount to deposit = ");
				double D=sc.nextDouble();
				M.deposit(D);
			}else if(choice == 2) {
				System.out.print("Amount to withdraw = ");
				double W=sc.nextDouble();
				M.withdraw(W);
			}else if(choice == 3) {
				System.out.println("Thank you!!");
				sc.close();
				break;
			}else {
				System.out.println("Invalid choice");
			}
		}
		System.out.println("================");
		System.out.println("YOKESHWARAN A");
		System.out.println("2117250020528");
		System.out.println("================");

	}
}
