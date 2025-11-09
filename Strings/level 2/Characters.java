import java.util.*;
import java.lang.Character;
class Characters{
    public static int Length(String str) {
    return str.length();
    }
    public static char[] unique(String str){
		int len=Length(str);
		char[] uni=new char[len];
		for(int i=0;i<len;i++){
			int k=0;
		    for(int j=i;j<len;j++){
				if(str.charAt(i)==str.charAt(j))
			k++;}
			if (k==1)
			   uni[i]=str.charAt(i);
		}
		return uni;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		char[] uni=unique(str);
		for(int i=0;i<Length(str);i++)
		   System.out.print(uni[i]);
	}
}