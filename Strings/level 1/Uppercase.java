import java.util.*;
class Uppercase {
public static void upper(String str){
	String str1="";
	for(int i=0;i<str.length();i++){
		char k = str.charAt(i);
	    if(k>='a' && k<='z')
		   k-=32;
           str1+=k;}
    System.out.println(str1);
}
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String str=sc.next();
	upper(str);
}
}