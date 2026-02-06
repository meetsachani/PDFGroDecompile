package oOOO0O0O.oOo000oo;

import java.util.Locale;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOo000oo.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C9754cWbN6pumKk {
    private static final String[] BINARY = new String[256];
    private static final String[] FLAGS = new String[64];
    private static final String[] TYPES = {"DATA", "HEADERS", "PRIORITY", "RST_STREAM", "SETTINGS", "PUSH_PROMISE", "PING", "GOAWAY", "WINDOW_UPDATE", "CONTINUATION"};

    static {
        int i = 0;
        int i2 = 0;
        while (true) {
            String[] strArr = BINARY;
            if (i2 >= strArr.length) {
                break;
            }
            strArr[i2] = String.format("%8s", new Object[]{Integer.toBinaryString(i2)}).replace(' ', '0');
            i2++;
        }
        String[] strArr2 = FLAGS;
        strArr2[0] = "";
        strArr2[1] = "END_STREAM";
        int[] iArr = {1};
        strArr2[8] = "PADDED";
        int i3 = iArr[0];
        strArr2[i3 | 8] = C2371HISPj7KHQ7.OooO0oO(new StringBuilder(), strArr2[i3], "|PADDED");
        strArr2[4] = "END_HEADERS";
        strArr2[32] = "PRIORITY";
        strArr2[36] = "END_HEADERS|PRIORITY";
        int[] iArr2 = {4, 32, 36};
        for (int i4 = 0; i4 < 3; i4++) {
            int i5 = iArr2[i4];
            int i6 = iArr[0];
            String[] strArr3 = FLAGS;
            int i7 = i6 | i5;
            strArr3[i7] = strArr3[i6] + '|' + strArr3[i5];
            StringBuilder sb = new StringBuilder();
            sb.append(strArr3[i6]);
            sb.append('|');
            strArr3[i7 | 8] = C2371HISPj7KHQ7.OooO0oO(sb, strArr3[i5], "|PADDED");
        }
        while (true) {
            String[] strArr4 = FLAGS;
            if (i < strArr4.length) {
                if (strArr4[i] == null) {
                    strArr4[i] = BINARY[i];
                }
                i++;
            } else {
                return;
            }
        }
    }

    public static String HISPj7KHQ7(boolean z, int i, int i2, byte b2, byte b3) {
        String str;
        String[] strArr = TYPES;
        String format = b2 < strArr.length ? strArr[b2] : String.format("0x%02x", new Object[]{Byte.valueOf(b2)});
        if (b3 == 0) {
            str = "";
        } else {
            if (!(b2 == 2 || b2 == 3)) {
                if (b2 == 4 || b2 == 6) {
                    str = b3 == 1 ? "ACK" : BINARY[b3];
                } else if (!(b2 == 7 || b2 == 8)) {
                    String[] strArr2 = FLAGS;
                    String str2 = b3 < strArr2.length ? strArr2[b3] : BINARY[b3];
                    str = (b2 != 5 || (b3 & 4) == 0) ? (b2 != 0 || (b3 & 32) == 0) ? str2 : str2.replace("PRIORITY", "COMPRESSED") : str2.replace("HEADERS", "PUSH_PROMISE");
                }
            }
            str = BINARY[b3];
        }
        return String.format(Locale.US, "%s 0x%08x %5d %-13s %s", new Object[]{z ? "<<" : ">>", Integer.valueOf(i), Integer.valueOf(i2), format, str});
    }
}
