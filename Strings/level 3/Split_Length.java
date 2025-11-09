import java.util.*;
class Split_Length {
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
        return Arrays.copyOf(word, j);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        String[][] str1 = nsplit(str);
        for (String[] ch : str1) {
            System.out.println(Arrays.toString(ch));
        }
    }
}
