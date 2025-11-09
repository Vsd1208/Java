import java.util.*;
class IllegalArgument{
public static void illegal(String str){
String str1=str.substring(0,str.length()+1);}
public static void illegal1(String str){
	try {
		    String t=str.substring(0,str.length()+1);
                System.out.println(t);
        } catch (StringIndexOutOfBoundsException e) {
            System.out.println("StringIndexOutOfBoundsException caught in illegal1()");
}}
public static void main(String[] args){
	Scanner sc = new Scanner(System.in);
	String str=sc.next();
	illegal(str);
	illegal1(str);
}
}