package oOOO0O0O.o0O00;

import java.io.File;
import java.io.IOException;
import java.util.Arrays;

public final class eyd3OXAZgV {
    public final File[] HISPj7KHQ7;
    public final File[] Wja3o2vx62;
    /* access modifiers changed from: private */
    public Wja3o2vx62 currentEditor;
    public final /* synthetic */ BsUTWEAMAI eyd3OXAZgV;
    /* access modifiers changed from: private */
    public final String key;
    /* access modifiers changed from: private */
    public final long[] lengths;
    /* access modifiers changed from: private */
    public boolean readable;
    /* access modifiers changed from: private */
    public long sequenceNumber;

    public eyd3OXAZgV(BsUTWEAMAI bsUTWEAMAI, String str) {
        this.eyd3OXAZgV = bsUTWEAMAI;
        this.key = str;
        this.lengths = new long[bsUTWEAMAI.valueCount];
        this.HISPj7KHQ7 = new File[bsUTWEAMAI.valueCount];
        this.Wja3o2vx62 = new File[bsUTWEAMAI.valueCount];
        StringBuilder sb = new StringBuilder(str);
        sb.append('.');
        int length = sb.length();
        for (int i = 0; i < bsUTWEAMAI.valueCount; i++) {
            sb.append(i);
            this.HISPj7KHQ7[i] = new File(bsUTWEAMAI.directory, sb.toString());
            sb.append(".tmp");
            this.Wja3o2vx62[i] = new File(bsUTWEAMAI.directory, sb.toString());
            sb.setLength(length);
        }
    }

    public static void OyIbF7L6XB(eyd3OXAZgV eyd3oxazgv, String[] strArr) {
        if (strArr.length == eyd3oxazgv.eyd3OXAZgV.valueCount) {
            int i = 0;
            while (i < strArr.length) {
                try {
                    eyd3oxazgv.lengths[i] = Long.parseLong(strArr[i]);
                    i++;
                } catch (NumberFormatException unused) {
                    throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
                }
            }
            return;
        }
        throw new IOException("unexpected journal line: " + Arrays.toString(strArr));
    }

    public final String OooO00o() {
        StringBuilder sb = new StringBuilder();
        for (long append : this.lengths) {
            sb.append(' ');
            sb.append(append);
        }
        return sb.toString();
    }
}
