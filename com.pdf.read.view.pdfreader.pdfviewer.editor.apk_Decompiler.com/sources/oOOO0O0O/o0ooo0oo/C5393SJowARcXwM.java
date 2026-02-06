package oOOO0O0O.o0Ooo0oO;

import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.o0Ooo0oO.SJowARcXwM  reason: case insensitive filesystem */
public abstract class C5393SJowARcXwM implements C5380OooOOo0 {
    private static final int DISTINCT_CHARS = 65536;

    public static String HISPj7KHQ7(char c) {
        char[] cArr = {'\\', 'u', 0, 0, 0, 0};
        for (int i = 0; i < 4; i++) {
            cArr[5 - i] = "0123456789ABCDEF".charAt(c & 15);
            c = (char) (c >> 4);
        }
        return String.copyValueOf(cArr);
    }

    public int Wja3o2vx62(CharSequence charSequence, int i) {
        int length = charSequence.length();
        C5505OooOOO0.OoooO(i, length);
        while (i < length) {
            if (eyd3OXAZgV(charSequence.charAt(i))) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public abstract boolean eyd3OXAZgV(char c);
}
