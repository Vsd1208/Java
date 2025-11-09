import java.util.*;
class Freq_chr{
    public static char[][] nrpt(String str){
		int len=str.length();
		char[][] uni=new char[len][2];
		for(int i=0;i<len;i++){
			int k=0;
			uni[i][0]=str.charAt(i);
		    for(int j=0;j<len;j++){
				if(str.charAt(i)==str.charAt(j))
			       k++;
			}
			uni[i][1]=(char)(k+'0');
		}
		return uni;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char[][] uni=nrpt(str);
		for(int i=0;i<str.length();i++)
		   System.out.print(" "+uni[i][0]+" "+uni[i][1]+" ");
	}
}