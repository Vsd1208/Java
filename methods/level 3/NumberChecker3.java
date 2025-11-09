import java.util.*;
class NumberChecker3{
    public static int digits(int num){
	    int k=0;
		while(num>0){
		  k++;
		  num/=10;}
	   return k;
	}
	public static void prime(int num){
	    int k=0;
	    for(int i=1;i<num;i++){
		    if(num%i==0)
			    k++;}
		if(k==2)
		    System.out.println("Prime Number");
		else
		    System.out.println("Not a Prime Number");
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
	public static void spy(int num){
		int[] digit=digit_array(num);
	    int t=0,k=digits(num);
		int s=0,p=1;
		for(int i=0;i<k;i++){
		   s+=digit[i];
		   p*=digit[i];
		}
		if(s==p)
			System.out.println("Spy Number");
		else
			System.out.println("Not a Spy Number");
	}
    public static void neon(int num){
	    int[] digit=digit_array(num);
		int k=digits(num),arm=0;
		for(int i=0;i<k;i++)
		  arm+=Math.pow(digit[i],2);
		if(arm==num)
			System.out.println("Neon Number");
		else
			System.out.println("Not a Neon Number");
    }
	public static void automorphic(int num){
	    int k=num*num;
		if(k==num%10)
		   System.out.println("Automorphic Number");
		else
		   System.out.println("Not a Automorphic Number");
    }			
	public static void buzz(int num){
		if(num/7==0||num%10==7)
		    System.out.println("Buzz Number");
		else 
		    System.out.println("Not a Buzz Number");
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number::");
		int num=sc.nextInt();
		prime(num);
		spy(num);
		neon(num);
		automorphic(num);
		buzz(num);
	}
}		   