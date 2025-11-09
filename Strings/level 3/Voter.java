import java.util.*;
class Voter {
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
		int[] age = new int[10];
		for(int i=0;i<10;i++)
		    age[i]=sc.nextInt();
	    String[][] vote = new String[10][2];
		for(int i=0;i<10;i++){
		    if(age[i]>=18){
			    vote[i][0]=String.valueOf(age[i]);
			    vote[i][1]="Can Vote";}
			else{
			    vote[i][0]=String.valueOf(age[i]);
			    vote[i][1]="Cannot Vote";}
			System.out.println(Arrays.toString(vote[i]));
		}
	}
}