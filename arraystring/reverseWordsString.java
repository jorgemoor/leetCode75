package arraystring;

public class reverseWordsString {
    public static String rws(String s) {
        char[] str = s.toCharArray();
        int n = str.length;
        reverse(str, 0, n - 1);
        int i = 0;
        int l = 0;
        int r = 0;
        while (i < n) {
            while (i < n && str[i] != ' ') {
                str[r++] = str[i++];
            }
            while (l < r) {
                reverse(str, l, r - 1);
                if (r < n)
                    str[r] = ' ';
                r++;
                l = r;
            }
            i++;
        }
        return new String(str, 0, r - 1);

    }

    static void reverse(char[] ch, int i, int j) {
        while (i < j) {
            char temp = ch[i];
            ch[i] = ch[j];
            ch[j] = temp;
            i++;
            j--;
        }
    }
}
