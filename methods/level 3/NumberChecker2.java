import java.util.*;
class NumberChecker2{
	public static int digits(int num){
	    int k=0;
		while(num>0){
		  k++;
		  num/=10;}
	   return k;
	}
	public static int[] digit_array(int num){
	    int k=digits(num),q=0,i=0;
	    int[] digit = new int[k];
		while(num>0){
		  q=num%10;
		  digit[i]=q;
		  num/=10;
		  i++;}
		return digit;
	}
	public static int[] reverse(int[] digit,int num){
	    int k=digits(num);
	    int[] rev = new int[k];
		for(int i=0;i<k;i++)
		    rev[k-1-i]=digit[i];
		return rev;}
	public static boolean compare(int[] digit,int[] rev,int num){
	    int t=0,k=digits(num);
		for(int i=0;i<k;i++){
		   if(digit[i]==rev[i])
		      t++;
		}
		if(t==k)
		   return true;
		else
		   return false;
	}
	public static void palindrome(int[] digit,int[] rev,int num){
	    boolean value=compare(digit,rev,num);
		if(value==true)
		   System.out.println("Palindrome");
		else
		   System.out.println("Not a Palindrome");
    }			
	public static void duck(int[] digit,int num){
	    int k=digits(num),z=0;
	    for(int i=0;i<k;i++){
		    if(digit[i]==0)
			    z++;
		}
		if(z==0)
		    System.out.println("Duck Number");
		else 
		    System.out.println("Not a Duck Number");
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number::");
		int num=sc.nextInt();
		int k=digits(num);
		System.out.println(k);
		int[] arr=digit_array(num);
		System.out.println(Arrays.toString(arr));
		int[] rev=reverse(arr,num);
		System.out.println(Arrays.toString(rev));
		palindrome(arr,rev,num);
		duck(arr,num);
	}
}		   