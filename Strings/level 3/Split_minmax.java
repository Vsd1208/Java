import java.util.*;
class Split_minmax {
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
    public static String[][] nsplit(String str) {
        int l = Length(str), i = 0, j = 0;
        String[][] word = new String[l][2];

        while (i < l) {
            if (word[j][0] == null) word[j][0] = "";

            char ch = str.charAt(i);
            if (ch != ' ') {
                word[j][0] += ch;
            } else if (!word[j][0].isEmpty()) {
                word[j][1] = String.valueOf(Length(word[j][0]));
                j++;
            }
            i++;
        }
        if (word[j][0] != null && !word[j][0].isEmpty()) {
            word[j][1] = String.valueOf(Length(word[j][0]));
            j++;
        }
        return Arrays.copyOf(word,j);
    }
    public static void minmax(String str){
	    String[][] word=nsplit(str);
		int l=word.length;
		String[] mm=new String[l];
		for(int i=0;i<l;i++)
		  mm[i]=word[i][1];
		Arrays.sort(mm);
		for(int i=0;i<l;i++){
		    if(word[i][1].equals(mm[0]))
		      System.out.println(word[i][0]);
		    if(word[i][1].equals(mm[l-1]))
		      System.out.println(word[i][0]);
	}}
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		String str=sc.nextLine();
        minmax(str);
    }
}
