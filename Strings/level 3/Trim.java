import java.util.*;
class Trim {
	public static String trims(String str){
	    String str1;
		int l=str.length();
		char ch=str.charAt(0);
	    char ch1=str.charAt(l-1);
		if(ch!=' '&&ch!=' ')
			str1=str;
        else if(ch==' ')
            str1=str.substring(1,l);
        else 
            str1=str.substring(0,l-1);
        return str1;			
	}
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String str2=str.trim();
		String str1=trims(str);
		System.out.println(str1);
		System.out.println(str2);
	}
}