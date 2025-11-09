import java.util.*;
class Sal_bonus{
	public static void main(String[] args){
		int salary,bonus,total=0;
		Scanner obj=new Scanner(System.in);
		System.out.print("Enter the Salary of the employee::");
		salary=obj.nextInt();
		System.out.print("Enter the bonus of the employee::");
		bonus=obj.nextInt();
		total=salary+bonus;
		System.out.println("The salary is INR "+salary+" and bonus is INR "+bonus+". Hence Total Income is INR "+total);
	}
}