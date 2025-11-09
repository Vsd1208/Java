import java.util.*;
class Football{
	public static int sum(int[] football){
		int s=0;
	   for(int i=0;i<11;i++)
		   s+=football[i];
	   return s;
	}
	public static int mean(int[] team){
		int k=sum(team);
		k/=11;
		return k;
	}
	public static int shortest(int[] team){
		int st=Integer.MAX_VALUE;
		for(int i=0;i<11;i++){
			if(st>team[i])
			   st=team[i];
		}
		return st;
	}
	public static int tallest(int[] team){
		int tl=Integer.MIN_VALUE;
		for(int i=0;i<11;i++){
			if(tl<team[i])
			   tl=team[i];
		}
		return tl;
	}
	public static void main(String[] args){
		int[] team=new int[11];
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the heights:");
		for(int i=0;i<11;i++)
			team[i]=sc.nextInt();
		int s=sum(team);
		int k=mean(team);
		int st=shortest(team);
		int tl=tallest(team);
		System.out.println(""+s+" "+k+" "+st+" "+tl);
	}
}
		   