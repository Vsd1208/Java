import java.util.*;
class Palindrome {
    public static void palin(String str) {
        String str1="";
		int i=0;
        while (i < str.length()) {
            str1+=str.charAt(str.length()-i-1);
            i++;
        }
        if (str.equals(str1))
		   System.out.println("Palindrome");
		else
		   System.out.println("Not a Palindrome");
    }
    public static String drome(String str, int i, String str1) {
    int l = str.length();
    if (i == l)
        return str1;
    str1 = str.charAt(i) + str1;
    return drome(str, i + 1, str1);
    }
	public static void strchar(String str){
	    char[] chr=str.toCharArray();
		int k=0;
		for(int i=0;i<str.length();i++){
		    if(chr[i]==str.charAt(str.length()-i-1))
			    k++;}
		if(k==str.length())
		    System.out.println("Palindrome");
	    else
		    System.out.println("Not a Palindrome");
	}
	public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        palin(str);
		String str1=drome(str,0,"");
		if(str1.equals(str))
		   System.out.println("Palindrome");
		else
		   System.out.println("Not a Palindrome");
		strchar(str);
    }
}
