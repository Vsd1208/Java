import java.util.*;
class NumberChecker4{
	public static int[] factor_array(int num){
	    int[] factor=new int[20];
		int i=1,j=0;
	    while(i<num){
		    if(num%i==0){
			    factor[j]=i;
                i++;
				j++;}
            else
                i++;			  
		}
		return factor;
	}
	public static int largest(int[] factor){
		int tl=Integer.MIN_VALUE;
		for(int i=0;i<20;i++){
			if(tl<factor[i])
			   tl=factor[i];
		}
		return tl;
	}
	public static int sum(int[] factor){
		int sum=0;
		for(int i=0;i<20;i++)
		    sum+=factor[i];
		return sum;}
	public static int product(int[] factor){
	    int p=1;
		for(int i=0;i<20;i++){
		   if(factor[i]!=0)
		      p*=factor[i];
		}
		return p;
	}
	public static double pro3(int[] factor){
	    double pro=1;
		for(int i=0;i<20;i++){
		    if(factor[i]!=0)
		pro*=Math.pow(factor[i],3);}
		return pro;
    }			
	public static void perfect(int[] factor,int num){
	    int s=sum(factor);
		if(s==num)
		    System.out.println("Perfect Number");
		else 
		    System.out.println("Not a Perfect Number");
	}
	public static void abundant(int[] factor,int num){
	    int s=sum(factor);
		if(s>num)
		    System.out.println("Abundant Number");
		else 
		    System.out.println("Not a Abundant Number");
	}
	public static void deficient(int[] factor,int num){
	    int s=sum(factor);
		if(s<num)
		    System.out.println("Deficient Number");
		else 
		    System.out.println("Not a Deficient Number");
	}
	public static void Strong(int num){
	    int sum=0;
	    while(num>0){
		    int p=1;
		    int k=num%10;
			for(int i=1;i<k;i++)
			   p*=i;
			sum+=p;
			num=num/10;}
		if(sum==num)
		    System.out.println("Strong Number");
		else
		    System.out.println("Not a Strong Number");
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number::");
		int num=sc.nextInt();
		int[] factor=factor_array(num);
		System.out.println(Arrays.toString(factor));
		int max=largest(factor);
		System.out.println(max);
		System.out.println(sum(factor));
		System.out.println(product(factor));
		System.out.println(pro3(factor));
		perfect(factor,num);
		abundant(factor,num);
		deficient(factor,num);
		Strong(num);
	}
}		   