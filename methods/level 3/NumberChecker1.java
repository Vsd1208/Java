import java.util.*;
class NumberChecker1{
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
	public static int sum(int[] digit,int num){
	    int k=digits(num);
	    int s=0;
		for(int i=0;i<k;i++)
		    s+=digit[i];
		return s;}
	public static int Sum_squares(int num){
	    int[] digit=digit_array(num);
		int k=digits(num),arm=0;
		for(int i=0;i<k;i++)
		  arm+=Math.pow(digit[i],2);
		return arm;
    }			
	public static void harshad(int[] digit,int num){
	    int s=sum(digit,num);
		if(num/s==0)
		    System.out.println("Harshad Number");
		else
		    System.out.println("Not a Harshad Number");
	}
	public static int[][] frequency(int[] digit,int num){
	    int k=digits(num);
		int[][] freq=new int[k][2];
		for(int i=0;i<k;i++){
			for(int j=0;j<k;j++){
			    if(digit[i]==digit[j]){
				    freq[i][0]=digit[i];
					freq[i][1]+=1;
				}
			}
		}
		return freq;
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number::");
		int num=sc.nextInt();
		int k=digits(num);
		System.out.println(k);
		int[] arr=digit_array(num);
		System.out.println(Arrays.toString(arr));
		int s=sum(arr,num);
		System.out.println(s);
		System.out.println(Sum_squares(num));
		harshad(arr,num);
		int[][] freq=frequency(arr,num);
		for(int i=0;i<k;i++){
			for(int j=0;j<2;j++){
			   System.out.print(""+freq[i][j]+" ");
			}
			System.out.println();
		}
	}
}		   