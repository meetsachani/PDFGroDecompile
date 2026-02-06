package oOOO0O0O.oOOO0Ooo;

import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;

/* renamed from: oOOO0O0O.oOOO0Ooo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9228Wja3o2vx62 {
    private static final String DIFF_END = "]";
    private static final String DIFF_START = "[";
    private static final String ELLIPSIS = "...";
    private final String actual;
    /* access modifiers changed from: private */
    public final int contextLength = 20;
    private final String expected;

    public C9228Wja3o2vx62(String str, String str2) {
        this.expected = str;
        this.actual = str2;
    }

    public static String HISPj7KHQ7(C9228Wja3o2vx62 wja3o2vx62) {
        int min = Math.min(wja3o2vx62.expected.length(), wja3o2vx62.actual.length());
        for (int i = 0; i < min; i++) {
            if (wja3o2vx62.expected.charAt(i) != wja3o2vx62.actual.charAt(i)) {
                return wja3o2vx62.expected.substring(0, i);
            }
        }
        return wja3o2vx62.expected.substring(0, min);
    }

    public static String Wja3o2vx62(C9228Wja3o2vx62 wja3o2vx62, String str) {
        int min = Math.min(wja3o2vx62.expected.length() - str.length(), wja3o2vx62.actual.length() - str.length()) - 1;
        int i = 0;
        while (i <= min) {
            String str2 = wja3o2vx62.expected;
            char charAt = str2.charAt((str2.length() - 1) - i);
            String str3 = wja3o2vx62.actual;
            if (charAt != str3.charAt((str3.length() - 1) - i)) {
                break;
            }
            i++;
        }
        String str4 = wja3o2vx62.expected;
        return str4.substring(str4.length() - i);
    }

    public final String DxDJysLV5r(String str) {
        String str2;
        String str3 = this.expected;
        if (str3 == null || (str2 = this.actual) == null || str3.equals(str2)) {
            return C5505OooOOO0.o00O0O(str, this.expected, this.actual);
        }
        C9227HISPj7KHQ7 hISPj7KHQ7 = new C9227HISPj7KHQ7(this);
        String HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
        String Wja3o2vx62 = hISPj7KHQ7.Wja3o2vx62();
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(HISPj7KHQ7);
        OooOO0O.append(hISPj7KHQ7.eyd3OXAZgV(this.expected));
        OooOO0O.append(Wja3o2vx62);
        String sb = OooOO0O.toString();
        StringBuilder OooOO0O2 = C2371HISPj7KHQ7.OooOO0O(HISPj7KHQ7);
        OooOO0O2.append(hISPj7KHQ7.eyd3OXAZgV(this.actual));
        OooOO0O2.append(Wja3o2vx62);
        return C5505OooOOO0.o00O0O(str, sb, OooOO0O2.toString());
    }
}
