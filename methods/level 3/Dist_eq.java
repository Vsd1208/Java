import java.util.*;
class Dist_eq{
	public static void dist(int x1,int y1,int x2,int y2){
	    double x=Math.pow((x1-x2),2);
		double y=Math.pow((y1-y2),2);
		double d=Math.sqrt(x+y);
		System.out.println(d);
	}
	public static void equation(int x1,int y1,int x2,int y2){
	    double x=x1-x2;
		double y=y1-y2;
		double[] eq=new double[2];
		eq[0]=y/x;
		eq[1]=y1-(eq[0]*x1);
		System.out.println(eq[0]+"  "+eq[1]);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    int x1=sc.nextInt();
		int y1=sc.nextInt();
		int x2=sc.nextInt();
		int y2=sc.nextInt();
		dist(x1,y1,x2,y2);
		equation(x1,y1,x2,y2);
	}
}