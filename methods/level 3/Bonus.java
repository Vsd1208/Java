import java.util.*;
class Bonus{
	public static int[][] details(){
	    int[][] status=new int[10][2];
		for(int i=0;i<10;i++){
		  status[i][0]=(int)((Math.random()*90000)+10000);
		  status[i][1]=(int)((Math.random()*5)+1);
		}
		return status;
	}
	public static void bonus(int[][] status){
	    double[][] sal=new double[10][2];
		for(int i=0;i<10;i++){
		    if(status[i][1]>5){
			   sal[i][1]=status[i][0]*0.05;
			   sal[i][0]=status[i][0]+sal[i][1];}
			else{
			   sal[i][1]=status[i][0]*0.02;
			sal[i][0]=status[i][0]+sal[i][1];}
		System.out.println(status[i][0]+"  "+status[i][1]+"  "+String.format("%.3f",sal[i][0])+"  "+String.format("%.3f",sal[i][1]));}
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		bonus(details());
	}
}