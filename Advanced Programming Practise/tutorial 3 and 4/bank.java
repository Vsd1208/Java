//Create a class BankAccount with attributes accountNumber, accountHolder, and balance. Write a method displayBalance() to show current balance.
import java.util.*;
class bank{
	String Accno,holder;
	int Balance;
	Scanner sc = new Scanner(System.in);
	void inputdetails(){
		Accno=sc.nextLine();
		holder=sc.nextLine();
		Balance=sc.nextInt();
	}
	void displayBalance(){
		System.out.println("The Current balance is:"+Balance);
	}
	public static void main(String[] args){
		bank b=new bank();
		b.inputdetails();
		b.displayBalance();
	}
}