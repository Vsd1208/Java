import java.util.*;
class Str_equal {
public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	System.out.print("Enter the first String :: ");
	String str1=sc.nextLine();
	System.out.print("Enter the second String :: ");
	String str2=sc.nextLine();
	int k=0;
	if(str1.length()==str2.length()){
	for(int i=0;i<str1.length();i++){
		if(str1.charAt(i)==str2.charAt(i))
			k++;
	}
	boolean q=str1.equals(str2);
	if (q==true && k==str1.length())
		System.out.println("Strings are equal");
	else
		System.out.println("Strings are not equal");
	}
	else
		System.out.println("Strings are not equal");
}
}