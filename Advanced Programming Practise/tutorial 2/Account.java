import java.util.*;
class Account{
    public static void main(String[] args){
		int[] arr=new int[5];
		int total=0;
		Scanner sc = new Scanner(System.in);
		for(int i=0;i<5;i++){
			arr[i]=sc.nextInt();
			total+=arr[i];
		}
		System.out.println("The total balance in the bank is : $"+total);
	}
}