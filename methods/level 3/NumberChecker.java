import java.util.*;
class NumberChecker{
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
	public static void Armstrong(int num){
	    int[] digit=digit_array(num);
		int k=digits(num),arm=0;
		for(int i=0;i<k;i++)
		  arm+=Math.pow(digit[i],3);
		if(arm==num)
            System.out.println("Armstrong Number");
        else
            System.out.println("Not an Armstrong Number");
    }			
	public static void shortest(int[] digit,int num){
	    int k=digits(num); 
		int st=Integer.MAX_VALUE;
		for(int i=0;i<k;i++){
			if(st>digit[i])
			   st=digit[i];
		}
		System.out.println("Shortest Number::"+st);
		Arrays.sort(digit);
		System.out.println("Second Shortest Number::"+digit[1]);
	}
	public static void largest(int[] digit,int num){
	    int k=digits(num);
		int tl=Integer.MIN_VALUE;
		for(int i=0;i<k;i++){
			if(tl<digit[i])
			   tl=digit[i];
		}
		System.out.println("Largest Number::"+tl);
		Arrays.sort(digit);
		System.out.println("Second Largest Number::"+digit[k-2]);
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number::");
		int num=sc.nextInt();
		int k=digits(num);
		System.out.println(k);
		int[] arr=digit_array(num);
		System.out.println(Arrays.toString(arr));
		Armstrong(num);
		largest(arr,num);
		shortest(arr,num);
		
	}
}		   