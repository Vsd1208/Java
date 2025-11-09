import java.util.*;
class Substring {
public static boolean compare(){
	Scanner sc=new Scanner(System.in);
    System.out.print("Enter the string::");
	String str=sc.next();
	String str2="";
	for(int i=0;i<=str.length()-3;i++)
		str2+=str.charAt(i);
	String str3=str.substring(0,str.length()-2);
	System.out.println(str2);
	System.out.println(str3);
	if (str2.equals(str3))
		return true;
	else
		return false;
}
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	boolean r;
	r=compare();
	if (r==true)
		System.out.println("Both substrings are equal");
	else
		System.out.println("Both substrings aren't equal");
}
}