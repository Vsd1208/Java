import java.util.*;
class Collinear{
	public static void triangle(int x1,int y1,int x2,int y2,int x3,int y3){
	    double area=0.5*((x1*(y2-y3))+(x2*(y3-y1))+(x3*(y1-y2)));
		if(area==0)
		   System.out.println("Collinear");
		else
		   System.out.println("Not Collinear");
	}
	public static void slope(int x1,int y1,int x2,int y2,int x3,int y3){
	    double m1=((y1-y2)/(x1-x2));
		double m2=((y2-y3)/(x2-x3));
		double m3=((y3-y1)/(x3-x1));
		if(m1==m2 && m2==m3)
		   System.out.println("Collinear");
		else
		   System.out.println("Not Collinear");
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    int x1=sc.nextInt();
		int y1=sc.nextInt();
		int x2=sc.nextInt();
		int y2=sc.nextInt();
		int x3=sc.nextInt();
		int y3=sc.nextInt();
		triangle(x1,y1,x2,y2,x3,y3);
		slope(x1,y1,x2,y2,x3,y3);
	}
}