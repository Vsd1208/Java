import java.util.*;
class Nullpoint {
public static void nullp(String str){
System.out.println(str.length());}
public static void nullp1(String str) {
        try {
            if (str.equals("")) {
                System.out.println("Empty string");
            }
        } catch (NullPointerException e) {
            System.out.println("NullPointerException caught");
        }
    }
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	String str;
	str="";
	nullp(str);
	nullp1(str);
}
}