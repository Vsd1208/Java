import java.util.*;
class Abundant_number{
	public static void main(String[] args){
		int num,sum=0;
		Scanner obj=new Scanner(System.in);
		num=obj.nextInt();
		for(int i=1;i<=(int)(num/2);i++){
			if(num/i==0)
				sum+=i;
		}
		if(sum>num)
			System.out.println("Abundant Number");
		else
			System.out.println("Not a Abundant Number");
	}
}