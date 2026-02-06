package oOOO0O0O.o0O0oOOO;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

/* renamed from: oOOO0O0O.o0O0oOOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C3933eyd3OXAZgV {
    public final /* synthetic */ BsUTWEAMAI HISPj7KHQ7;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final String f4130b;
    /* access modifiers changed from: private */
    public final long[] c;
    /* access modifiers changed from: private */
    public boolean d;
    /* access modifiers changed from: private */
    public C3932Wja3o2vx62 e;
    /* access modifiers changed from: private */
    public long f;

    public C3933eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, String str) {
        this.HISPj7KHQ7 = bsUTWEAMAI;
        this.f4130b = str;
        this.c = new long[bsUTWEAMAI.i];
    }

    public static void cWbN6pumKk(C3933eyd3OXAZgV eyd3oxazgv, String[] strArr) {
        if (strArr.length == eyd3oxazgv.HISPj7KHQ7.i) {
            int i = 0;
            while (i < strArr.length) {
                try {
                    eyd3oxazgv.c[i] = Long.parseLong(strArr[i]);
                    i++;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                }
            }
            return;
        }
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public final File HISPj7KHQ7(int i) {
        File o000oOoO = this.HISPj7KHQ7.c;
        return new File(o000oOoO, this.f4130b + "." + i);
    }

    public final File SJowARcXwM(int i) {
        File o000oOoO = this.HISPj7KHQ7.c;
        return new File(o000oOoO, this.f4130b + "." + i + ".tmp");
    }

    public final String Wja3o2vx62() {
        StringBuilder sb = new StringBuilder();
        for (long append : this.c) {
            sb.append(' ');
            sb.append(append);
        }
        return sb.toString();
    }
}
