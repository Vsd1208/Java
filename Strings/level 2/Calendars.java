import java.util.*;
class Calendars{
	public static String month(int m){
	    String[] month_n={"January","February","March","April","May","June","July","August","September","October","November","December"};
		return month_n[m-1];
	}
	public static int month_days(int m,int y){
	    int[] month_day={31,28,31,30,31,30,31,31,30,31,30,31};
		if((y%4==0&&y%100!=0)||(y%400==0))
		   month_day[1]++;
		return month_day[m-1];
	}
	public static int first_day(int m,int y){
		int q = 1; // Day of month
        int k = y % 100;
        int j = y / 100;
        int h = (q + 13 * (m + 1) / 5 + k + k / 4 + j / 4 + 5 * j) % 7;
		return (h+6)%7;
	}
	public static void calendar(int m,int y){
		System.out.println(month(m)+" "+y);
		String[] day_n={"Sun","Mon","Tue","Wed","Thu","Fri","Sat"};
		for(int i=0;i<7;i++)
			System.out.print(day_n[i]+" ");
		int d=first_day(m,y);
		System.out.println();
		for(int i=0;i<d;i++)
			System.out.print("    ");
		int md=month_days(m,y);
		for(int i=1;i<md;i++){
			if(i<10)
			  System.out.print("  "+i+" ");
		    else
				System.out.print(" "+i+" ");
			if((i+d)%7==0)
				System.out.println();
		}
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    int y=sc.nextInt();
		int m=sc.nextInt();
		calendar(m,y);
	}
}		   