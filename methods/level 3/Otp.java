import java.util.*;
class Otp{
	public static int[] random(){
	    int[] otp=new int[6];
        for(int i=0;i<6;i++)
            otp[i]=(int)(Math.random()*10);//to get int digits from 1 to 9
		return otp;
	}
	public static boolean check(int[][] otp){
	    int k=0;
	    for(int i=0;i<10;i++){
		    for(int j=0;j<10;j++){
			  if(otp[i]!=otp[j])   k++;
			}}
	    if(k==90)
		  return true;
		else
		  return false;
	}
	public static void main(String[] args){
		Scanner sc = new Scanner(System.in);
	    int[][] otp=new int[10][6];
		for(int i=0;i<10;i++){
		   otp[i]=random();
		System.out.println(Arrays.toString(otp[i]));}
		boolean unique=check(otp);
		if(unique==true)
		   System.out.println("All are unique");
		else
		   System.out.println("All are not unique");
	}
}		   