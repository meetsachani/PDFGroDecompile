package oOOO0O0O.oOOO0O0;

import java.io.BufferedWriter;
import java.io.OutputStreamWriter;
import java.util.Iterator;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oOOO00oO.OooO00o;
import oOOO0O0O.oOOO00oo.C9198HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOO0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C9202Wja3o2vx62 extends BufferedWriter {
    private static final int LINE_LENGTH = 64;
    private char[] buf = new char[64];
    private final int nlLength;

    public C9202Wja3o2vx62(OutputStreamWriter outputStreamWriter) {
        super(outputStreamWriter);
        String Wja3o2vx62 = OooO00o.Wja3o2vx62();
        this.nlLength = Wja3o2vx62 != null ? Wja3o2vx62.length() : 2;
    }

    public final void Wja3o2vx62(C9201HISPj7KHQ7 hISPj7KHQ7) {
        char[] cArr;
        int i;
        write("-----BEGIN " + hISPj7KHQ7.eyd3OXAZgV() + "-----");
        newLine();
        if (!hISPj7KHQ7.Wja3o2vx62().isEmpty()) {
            Iterator it2 = hISPj7KHQ7.Wja3o2vx62().iterator();
            if (!it2.hasNext()) {
                newLine();
            } else {
                C2371HISPj7KHQ7.OooOo00(it2.next());
                throw null;
            }
        }
        byte[] HISPj7KHQ7 = C9198HISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7.HISPj7KHQ7());
        int i2 = 0;
        while (i2 < HISPj7KHQ7.length) {
            int i3 = 0;
            while (true) {
                cArr = this.buf;
                if (i3 == cArr.length || (i = i2 + i3) >= HISPj7KHQ7.length) {
                    write(cArr, 0, i3);
                    newLine();
                    i2 += this.buf.length;
                } else {
                    cArr[i3] = (char) HISPj7KHQ7[i];
                    i3++;
                }
            }
            write(cArr, 0, i3);
            newLine();
            i2 += this.buf.length;
        }
        write("-----END " + hISPj7KHQ7.eyd3OXAZgV() + "-----");
        newLine();
    }
}
