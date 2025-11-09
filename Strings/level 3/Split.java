import java.util.*;
class Split {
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
	public static String[] nsplit(String str){
		int l=Length(str),i=0,j=0;
		String[] word=new String[l];
		while(i<l){
			if(word[j]==null)word[j]="";
			if(str.charAt(i)!=' ')
				word[j]+=str.charAt(i);
			else
				j++;
			if(word[j]==null)word[j]="";
		i++;}
		return word;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String[] str1=nsplit(str);
		String[] str2=str.split(" ");
		System.out.println(Arrays.toString(str1));
		System.out.println(Arrays.toString(str2));
	}
}