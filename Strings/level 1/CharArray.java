import java.util.*;
class CharArray {
public static char[] str_arr(String str){
	char[] ch=new char[str.length()];
	for(int i=0;i<str.length();i++)
		ch[i]=str.charAt(i);
	return ch;
}
public static boolean str_arr1(String str,char[] ch){
	char[] chr=str.toCharArray();
	int k=0;
	for(int i=0;i<str.length();i++){
		if(chr[i]==ch[i])
			k+=1;
	}
	if (k==str.length())
		return true;
	else
		return false;
}
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String str=sc.next();
	char[] ch=str_arr(str);
	boolean r=str_arr1(str,ch);
	if (r)
		System.out.println(ch);
	else
		System.out.println("failed");
}
}	