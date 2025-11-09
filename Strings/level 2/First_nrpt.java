import java.util.*;
class First_nrpt{
    public static char nrpt(String str){
		int len=str.length();
		char uni='\0';
		for(int i=0;i<len;i++){
			int k=0;
		    for(int j=i;j<len;j++){
				if(str.charAt(i)==str.charAt(j))
			k++;}
			if (k==1)
			   uni=str.charAt(i);
			break;
		}
		return uni;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char uni=nrpt(str);
		System.out.print(uni);
	}
}