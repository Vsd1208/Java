//Write a Java program with a class Student having attributes rollNo, name, and marks. Create a method display() to print student info. Create and display two student objects.
import java.util.*;
class Student{
	int rollNo,marks;
	String name;
	Scanner sc = new Scanner(System.in);
	void input(){
		rollNo=sc.nextInt();
		sc.nextLine();
		name=sc.nextLine();
		marks=sc.nextInt();
	}
	void display(){
		System.out.println("The rollNo of the student is::"+rollNo);
		System.out.println("the name of the Student is::"+name);
		System.out.println("The marks of the Student is::"+marks);
	}
	public static void main(String[] args){
		Student s1=new Student();
		s1.input();
		s1.display();
		Student s2=new Student();
		s2.input();
		s2.display();
	}
}	