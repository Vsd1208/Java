//Create a class Movie with attributes title, genre, and rating. Create a method to display all movie details. Write a program to create a movie object and call the method.
import java.util.*;
class Movie{
	String title,genre,rating;
	Scanner sc = new Scanner(System.in);
	void input(){
		title=sc.nextLine();
		genre=sc.nextLine();
		rating=sc.nextLine();
	}
	void display(){
		System.out.println("The title of the movie is::"+title);
		System.out.println("The genre of the movie is:"+genre);
		System.out.println("The rating of the movie is:"+rating);
	}
	public static void main(String[] args){
		Movie m = new Movie();
		m.input();
		m.display();
	}
}