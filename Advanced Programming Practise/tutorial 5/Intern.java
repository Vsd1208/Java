import java.util.*;
class Intern{
	public String name;
	public int months;
	Intern(){
		name="Unknown";
		months=0;
	}
	public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        Intern i = new Intern();
        i.name=sc.nextLine();
        i.months=sc.nextInt();
        System.out.println("The name of the Intern is::"+i.name);
        System.out.printf("The time duration of student is %d",i.months);
}	
	}