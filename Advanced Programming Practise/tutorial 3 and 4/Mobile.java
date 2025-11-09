//Define a class Mobile with properties like brand, model, and price. Add a method showDetails() to print mobile info. Create three objects with different values.
import java.util.*;
class Mobile{
	String Brand;
	String Model;
	int Price;
	Scanner sc= new Scanner(System.in);
	Mobile(){
		Brand=sc.next();
		Model=sc.next();
		Price=sc.nextInt();
	}
	void Showdetails(){
		System.out.println("The Brand of the Mobile is:"+Brand);
		System.out.println("The Model of the Mobile is:"+Model);
		System.out.println("The Price of the Mobile is:"+Price);
	}
	public static void main(String[] args){
		Mobile m1 = new Mobile();
		m1.Showdetails();
		Mobile m2 = new Mobile();
		m2.Showdetails();
		Mobile m3 = new Mobile();
		m3.Showdetails();
	}
}
	