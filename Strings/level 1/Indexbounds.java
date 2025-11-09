import java.util.*;
class Indexbounds{
public static void indexbound(String str){
	char[] ch=new char[str.length()-1];
	for(int i=0;i<str.length();i++){
		ch[i]=str.charAt(i);
	}
}
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String str=sc.next();
indexbound(str);}
}