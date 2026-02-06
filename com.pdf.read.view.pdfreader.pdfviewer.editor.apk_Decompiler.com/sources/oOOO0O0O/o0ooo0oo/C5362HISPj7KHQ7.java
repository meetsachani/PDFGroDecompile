package oOOO0O0O.o0Ooo0oO;

/* renamed from: oOOO0O0O.o0Ooo0oO.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C5362HISPj7KHQ7 {
    private static final char CASE_MASK = ' ';

    public static String DxDJysLV5r(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            if (Wja3o2vx62(str.charAt(i))) {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (Wja3o2vx62(c)) {
                        charArray[i] = (char) (c ^ CASE_MASK);
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
            i++;
        }
        return str;
    }

    public static boolean HISPj7KHQ7(CharSequence charSequence, String str) {
        char c;
        int length = charSequence.length();
        if (charSequence == str) {
            return true;
        }
        if (length != str.length()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            char charAt = charSequence.charAt(i);
            char charAt2 = str.charAt(i);
            if (charAt != charAt2 && ((c = (char) ((charAt | CASE_MASK) - 'a')) >= 26 || c != ((char) ((charAt2 | CASE_MASK) - 'a')))) {
                return false;
            }
        }
        return true;
    }

    public static boolean Wja3o2vx62(char c) {
        return c >= 'a' && c <= 'z';
    }

    public static String eyd3OXAZgV(String str) {
        int length = str.length();
        int i = 0;
        while (i < length) {
            char charAt = str.charAt(i);
            if (charAt < 'A' || charAt > 'Z') {
                i++;
            } else {
                char[] charArray = str.toCharArray();
                while (i < length) {
                    char c = charArray[i];
                    if (c >= 'A' && c <= 'Z') {
                        charArray[i] = (char) (c ^ CASE_MASK);
                    }
                    i++;
                }
                return String.valueOf(charArray);
            }
        }
        return str;
    }
}
