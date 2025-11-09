import java.util.*;
class arr_factors {
	public static void main(String[] args){
		Scanner obj=new Scanner(System.in);
		int n,p=0;
		n=obj.nextInt();
		int[] arr=new int[n];
		for(int i=1;i<=n;i++){
			if(n/i==0){
				arr[p]=i;
			p++;}
		}
		int q=p;
		for(int i=0;i<q;i++){
		System.out.print(arr[i]+" , ");}
	}
}