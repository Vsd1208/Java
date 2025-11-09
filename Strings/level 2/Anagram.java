import java.util.*;
class Anagram{
    public static String nrpt(String str){
		int len=str.length();
		char[] ch=str.toCharArray();
		Arrays.sort(ch);
		String uni="";
		for(int i=0;i<len;i++){
			int k=0;
		    for(int j=0;j<len;j++){
				if(ch[i]==ch[j])
			       k++;
			}
			uni+=(char)(k);
		}
		return uni;
	}
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		String str=sc.next();
		String str1=sc.next();
		String uni=nrpt(str);
		String uni1=nrpt(str1);
		if(uni.equals(uni1))
		    System.out.println("Anagram");
		else
		    System.out.println("Not an Anagram");
	}
}