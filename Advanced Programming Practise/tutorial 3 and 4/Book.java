//Define a class Book with attributes title, author, and price. Write a method discountedPrice() that takes discount % and returns price after discount. Create object and test it.
import java.util.*;
class Book{
	String title,author;
	int price,discount;
	Scanner sc=new Scanner(System.in);
	float discountedPrice(){
		title=sc.nextLine();
		author=sc.nextLine();
		price=sc.nextInt();
		discount=sc.nextInt();
		float d=(price*discount)/100;
		return d;
	}
	public static void main(String[] args){
		Book b = new Book();
		float dis=b.discountedPrice();
		float total=b.price-dis;
	    System.out.println("The Total price after discount is : "+total);
	}
}