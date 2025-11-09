import java.util.*;
class Letter_str {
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
	public static String[][] vc(String str){
		String[][] details = new String[Length(str)][2];
		for(int i=0;i<Length(str);i++){
		    char ch=str.charAt(i);
			char c=ch;
			details[i][0]=String.valueOf(c);
			if(ch>='A'&& ch<='Z'){
			ch+=32;}
			if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
			   details[i][1]="Vowel";
			else if(ch>'a' && ch<='z')
			   details[i][1]="Consonant";
			else
			   details[i][1]="Not a Letter";
		}
		return details;
	}
	public static void main(String[] args){
	    Scanner sc=new Scanner(System.in);
		String str=sc.nextLine();
		String[][] word=vc(str);
		for(int i=0;i<Length(str);i++)
		   System.out.println(Arrays.toString(word[i]));
	}
}