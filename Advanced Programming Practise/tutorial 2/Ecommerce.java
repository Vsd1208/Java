import java.util.*;
class Order{
	public static int orders(int arr[]){
		int n=arr.length,total=0;
		for(int i=0;i<n;i++)
			total+=arr[i];
	    return total;
	}
}
class Ecommerce extends Order{
    public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int[] oday = new int[100];
		int i=0;
		boolean k=true;
		while(k==true){
			oday[i]=sc.nextInt();//to stop enter 0
		    if(oday[i]!=0){
				++i;
				k=true;
			}
			else
				k=false;
		}
		int total=orders(oday);
		System.out.println("The total price of all orders today is:: "+total);
	}
}