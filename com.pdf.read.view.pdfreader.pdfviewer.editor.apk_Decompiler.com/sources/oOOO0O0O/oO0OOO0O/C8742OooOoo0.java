package oOOO0O0O.oO0ooO0O;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0ooO0O.OooOoo0  reason: case insensitive filesystem */
public abstract class C8742OooOoo0 {
    @NotNull
    private static final byte[] ESCAPE_MARKERS;
    @NotNull
    private static final String[] ESCAPE_STRINGS;
    public static final /* synthetic */ int HISPj7KHQ7 = 0;

    static {
        String[] strArr = new String[93];
        for (int i = 0; i < 32; i++) {
            strArr[i] = "\\u" + DxDJysLV5r(i >> 12) + DxDJysLV5r(i >> 8) + DxDJysLV5r(i >> 4) + DxDJysLV5r(i);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        ESCAPE_STRINGS = strArr;
        byte[] bArr = new byte[93];
        for (int i2 = 0; i2 < 32; i2++) {
            bArr[i2] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        ESCAPE_MARKERS = bArr;
    }

    public static final char DxDJysLV5r(int i) {
        int i2 = i & 15;
        return (char) (i2 < 10 ? i2 + 48 : i2 + 87);
    }

    public static final byte[] HISPj7KHQ7() {
        return ESCAPE_MARKERS;
    }

    public static final String[] Wja3o2vx62() {
        return ESCAPE_STRINGS;
    }

    public static final void eyd3OXAZgV(StringBuilder sb, String str) {
        C8255OooO0o0.OooOOO0(str, "value");
        sb.append('\"');
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            String[] strArr = ESCAPE_STRINGS;
            if (charAt < strArr.length && strArr[charAt] != null) {
                sb.append(str, i, i2);
                sb.append(strArr[charAt]);
                i = i2 + 1;
            }
        }
        if (i != 0) {
            sb.append(str, i, str.length());
        } else {
            sb.append(str);
        }
        sb.append('\"');
    }
}
