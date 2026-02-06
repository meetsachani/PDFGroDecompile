package oOOO0O0O.o0oOo0O0;

import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;

/* renamed from: oOOO0O0O.o0oOo0O0.R7N8DF4OVS  reason: case insensitive filesystem */
public abstract class C4829R7N8DF4OVS {
    public static final Charset HISPj7KHQ7 = Charset.forName(C.UTF8_NAME);
    private static final char[] c = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String HISPj7KHQ7(String str) {
        String str2;
        StringBuilder sb = new StringBuilder(str.length() * 2);
        sb.append('\"');
        for (int i = 0; i < str.length(); i++) {
            char charAt = str.charAt(i);
            if (charAt == 0) {
                str2 = "\\000";
            } else if (charAt == 13) {
                str2 = "\\t";
            } else if (charAt == '\"') {
                str2 = "\\\"";
            } else if (charAt == '\\') {
                str2 = "\\\\";
            } else if (charAt == 9) {
                str2 = "\\r";
            } else if (charAt != 10) {
                if (charAt < ' ' || charAt > '~') {
                    sb.append("\\u");
                    char[] cArr = c;
                    sb.append(cArr[(charAt >> 12) & 15]);
                    sb.append(cArr[(charAt >> 8) & 15]);
                    sb.append(cArr[(charAt >> 4) & 15]);
                    charAt = cArr[charAt & 15];
                }
                sb.append(charAt);
            } else {
                str2 = "\\n";
            }
            sb.append(str2);
        }
        sb.append('\"');
        return sb.toString();
    }
}
