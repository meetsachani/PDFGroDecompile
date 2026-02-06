package com.airbnb.lottie.parser.moshi;

import java.io.Closeable;
import java.util.Arrays;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oo.C3214HISPj7KHQ7;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;

public abstract class HISPj7KHQ7 implements Closeable {
    private static final String[] REPLACEMENT_CHARS = new String[128];
    public static final /* synthetic */ int o0000Oo0 = 0;
    public int[] o0000OO;
    public int o0000OO0;
    public String[] o0000OOO;
    public int[] o0000OOo;

    static {
        for (int i = 0; i <= 31; i++) {
            REPLACEMENT_CHARS[i] = String.format("\\u%04x", new Object[]{Integer.valueOf(i)});
        }
        String[] strArr = REPLACEMENT_CHARS;
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
    }

    public static void Wja3o2vx62(C8803OyIbF7L6XB oyIbF7L6XB, String str) {
        String str2;
        String[] strArr = REPLACEMENT_CHARS;
        oyIbF7L6XB.o00000o0(34);
        int length = str.length();
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            char charAt = str.charAt(i2);
            if (charAt < 128) {
                str2 = strArr[charAt];
                if (str2 == null) {
                }
            } else if (charAt == 8232) {
                str2 = "\\u2028";
            } else if (charAt == 8233) {
                str2 = "\\u2029";
            }
            if (i < i2) {
                oyIbF7L6XB.o0000OOO(i, i2, str);
            }
            oyIbF7L6XB.o0000OOo(str2);
            i = i2 + 1;
        }
        if (i < length) {
            oyIbF7L6XB.o0000OOO(i, length, str);
        }
        oyIbF7L6XB.o00000o0(34);
    }

    public abstract void DxDJysLV5r();

    public abstract void OooO0O0();

    public abstract boolean OooO0oo();

    public abstract boolean OooOOO();

    public abstract double OooOOOo();

    public abstract int OooOOoo();

    public abstract String OooOo0o();

    public abstract JsonReader$Token OooOoOO();

    public final void Oooo000(int i) {
        int i2 = this.o0000OO0;
        int[] iArr = this.o0000OO;
        if (i2 == iArr.length) {
            if (i2 != 256) {
                this.o0000OO = Arrays.copyOf(iArr, iArr.length * 2);
                String[] strArr = this.o0000OOO;
                this.o0000OOO = (String[]) Arrays.copyOf(strArr, strArr.length * 2);
                int[] iArr2 = this.o0000OOo;
                this.o0000OOo = Arrays.copyOf(iArr2, iArr2.length * 2);
            } else {
                throw new JsonDataException("Nesting too deep at " + getPath());
            }
        }
        int[] iArr3 = this.o0000OO;
        int i3 = this.o0000OO0;
        this.o0000OO0 = i3 + 1;
        iArr3[i3] = i;
    }

    public abstract int Oooo00O(C3214HISPj7KHQ7 hISPj7KHQ7);

    public abstract void Oooo0o();

    public abstract void Oooo0o0();

    public final void OoooO00(String str) {
        StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " at path ");
        OooOO0o.append(getPath());
        throw new JsonEncodingException(OooOO0o.toString());
    }

    public abstract void OyIbF7L6XB();

    public abstract void eyd3OXAZgV();

    public final String getPath() {
        int i = this.o0000OO0;
        int[] iArr = this.o0000OO;
        String[] strArr = this.o0000OOO;
        int[] iArr2 = this.o0000OOo;
        StringBuilder sb = new StringBuilder("$");
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = iArr[i2];
            if (i3 == 1 || i3 == 2) {
                sb.append('[');
                sb.append(iArr2[i2]);
                sb.append(']');
            } else if (i3 == 3 || i3 == 4 || i3 == 5) {
                sb.append('.');
                String str = strArr[i2];
                if (str != null) {
                    sb.append(str);
                }
            }
        }
        return sb.toString();
    }
}
