package oOOO0O0O.o0O0o0;

import java.io.Writer;

public final class BsUTWEAMAI {

    /* renamed from: b  reason: collision with root package name */
    private static final char[] f4100b = {'\\', '\"'};
    private static final char[] c = {'\\', '\\'};
    private static final char[] d = {'\\', 'n'};
    private static final char[] e = {'\\', 'r'};
    private static final char[] f = {'\\', 't'};
    private static final char[] g = {'\\', 'u', '2', '0', '2', '8'};
    private static final char[] h = {'\\', 'u', '2', '0', '2', '9'};
    private static final char[] i = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};
    public final Writer HISPj7KHQ7;

    public BsUTWEAMAI(Writer writer) {
        this.HISPj7KHQ7 = writer;
    }

    public final void HISPj7KHQ7(String str) {
        char[] cArr;
        Writer writer = this.HISPj7KHQ7;
        writer.write(34);
        int length = str.length();
        char[] cArr2 = new char[length];
        str.getChars(0, length, cArr2, 0);
        int i2 = 0;
        for (int i3 = 0; i3 < length; i3++) {
            char c2 = cArr2[i3];
            if (c2 == '\"') {
                cArr = f4100b;
            } else if (c2 == '\\') {
                cArr = c;
            } else if (c2 == 10) {
                cArr = d;
            } else if (c2 == 13) {
                cArr = e;
            } else if (c2 == 9) {
                cArr = f;
            } else if (c2 == 8232) {
                cArr = g;
            } else if (c2 == 8233) {
                cArr = h;
            } else if (c2 < 0 || c2 > 31) {
                cArr = null;
            } else {
                char[] cArr3 = {'\\', 'u', '0', '0', '0', '0'};
                char[] cArr4 = i;
                cArr3[4] = (char) ((char) ((char) ((char) cArr4[(c2 >> 4) & 15])));
                cArr3[5] = (char) ((char) ((char) ((char) cArr4[c2 & 15])));
                cArr = cArr3;
            }
            if (cArr != null) {
                writer.write(cArr2, i2, i3 - i2);
                writer.write(cArr);
                i2 = i3 + 1;
            }
        }
        writer.write(cArr2, i2, length - i2);
        writer.write(34);
    }
}
