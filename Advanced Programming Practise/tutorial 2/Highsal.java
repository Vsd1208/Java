import java.util.*;
class Highsal{
	public static int maximum(int arr[]){
		int n=arr.length,m=0;
		for(int i=0;i<n;i++){
			if(m<=arr[i])
		m=arr[i];}
		return m;
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		int[] sal=new int[100];
		int i=0,max=0;
		boolean k=true;
		while(k==true){
			sal[i]=sc.nextInt();//to end type 0
			if(sal[i]!=0){
				++i;
				k=true;
			}
			else
				k=false;
		}
		max=maximum(sal);
		System.out.println("The maximum salary in the company is:: "+max);
	}			
}