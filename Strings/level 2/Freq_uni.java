import java.util.*;
class Freq_uni {
    public static char[] unichr(String str) {
        char[] uc = new char[str.length()];
        int i = 0;
        while (i < str.length()) {
            char ch = str.charAt(i);
            if (!Character.isLetter(ch))
                uc[i] = ch;
            else
                uc[i] = '\0';
            i++;
        }
        return uc;
    }
    public static char[][] nrpt(String str) {
        int len = str.length();
        char[][] uni = new char[len][2];
        char[] uc = unichr(str);
        for (int i = 0; i < len; i++) {
            if (uc[i] == '\0') continue;
            int k = 0;
            for (int j = 0; j < len; j++) {
                if (uc[i] != '\0' && uc[i] == uc[j])
                    k++;
            }
            uni[i][0] = uc[i];
            if (k <= 9)
                uni[i][1] = (char)(k + '0');
            else
                uni[i][1] = '?';
        }
        return uni;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.next();
        char[][] uni = nrpt(str);
        for (int i = 0; i < str.length(); i++) {
            if (uni[i][0] != '\0')
                System.out.print(" " + uni[i][0] + " " + uni[i][1] + " ");
        }
    }
}
