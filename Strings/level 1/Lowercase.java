import java.util.*;
class Lowercase {
public static void lower(String str){
	String str1="";
	for(int i=0;i<str.length();i++){
		char k = str.charAt(i);
	    if(k>='A' && k<='Z')
		   k+=32;
           str1+=k;}
    System.out.println(str1);
}
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String str=sc.next();
	String str2=str.toLowerCase();
	lower(str);
	System.out.println(str2);
}
}