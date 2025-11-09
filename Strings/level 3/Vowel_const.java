import java.util.*;
class Vowel_const {
    public static int Length(String str) {
        int count = 0;
        try {
            while (true) {
                str.charAt(count); 
                count++;
            }
        } catch (StringIndexOutOfBoundsException e) {
        }
        return count;
    }
	public static void vc(String str){
	    int v=0,c=0;
		for(int i=0;i<Length(str);i++){
		    char ch=str.charAt(i);
			if(ch>='A'&& ch<='Z')
			   ch+=32;
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			   v++;
			else
			   c++;
		}
		System.out.println("Vowels : "+v+" Consonants : "+c);
	}
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		vc(str);
	}
}