package oOOO0O0O.o0ooO0OO;

import java.util.regex.Pattern;
import oOOO0O0O.o0oo0ooo.C6653OooOOOo;

/* renamed from: oOOO0O0O.o0ooO0OO.OooOOOO  reason: case insensitive filesystem */
public final class C6708OooOOOO implements C6653OooOOOo {
    private static final Pattern DATE_PATTERN = Pattern.compile("(\\d{2,4}-\\d{2}-\\d{2,4})");
    public static final C6708OooOOOO HISPj7KHQ7 = new Object();

    public final boolean HISPj7KHQ7(int i, char[] cArr, C6736OoooO[] ooooOArr) {
        char c;
        if (ooooOArr == null) {
            c = cArr[i];
        } else {
            c = (char) ooooOArr[Math.min(i, ooooOArr.length - 1)].DxDJysLV5r.OooO0OO(cArr[i]);
        }
        if (c == '-') {
            int max = Math.max(i - 8, 0);
            if (DATE_PATTERN.matcher(String.valueOf(cArr, max, Math.min(16, cArr.length - max))).find()) {
                return false;
            }
        }
        if (c <= ' ' || c == '-' || c == 8208) {
            return true;
        }
        if (c < 8194) {
            return false;
        }
        if (c >= 8194 && c <= 8203) {
            return true;
        }
        if (c >= 11904 && c < 55200) {
            return true;
        }
        if (c >= 63744 && c < 64256) {
            return true;
        }
        if (c < 65072 || c >= 65104) {
            return c >= 65377 && c < 65440;
        }
        return true;
    }
}
