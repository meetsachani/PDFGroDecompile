package oOOO0O0O.o00ooO00;

import android.os.Trace;
import oOOO0O0O.o000OoOO.C1459OyIbF7L6XB;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o00ooO00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C3322R7N8DF4OVS {
    private static final int MAX_DEPTH = 5;
    private int depthPastMaxDepth = 0;
    private final String[] sections = new String[5];
    private final long[] startTimeNs = new long[5];
    private int traceDepth = 0;

    public final void HISPj7KHQ7(String str) {
        int i = this.traceDepth;
        if (i == 5) {
            this.depthPastMaxDepth++;
            return;
        }
        this.sections[i] = str;
        this.startTimeNs[i] = System.nanoTime();
        int i2 = C1459OyIbF7L6XB.HISPj7KHQ7;
        Trace.beginSection(str);
        this.traceDepth++;
    }

    public final float Wja3o2vx62(String str) {
        int i = this.depthPastMaxDepth;
        if (i > 0) {
            this.depthPastMaxDepth = i - 1;
            return 0.0f;
        }
        int i2 = this.traceDepth - 1;
        this.traceDepth = i2;
        if (i2 == -1) {
            throw new IllegalStateException("Can't end trace section. There are none.");
        } else if (str.equals(this.sections[i2])) {
            int i3 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.endSection();
            return ((float) (System.nanoTime() - this.startTimeNs[this.traceDepth])) / 1000000.0f;
        } else {
            throw new IllegalStateException(C2371HISPj7KHQ7.OooO0oO(C2371HISPj7KHQ7.OooOOO0("Unbalanced trace call ", str, ". Expected "), this.sections[this.traceDepth], "."));
        }
    }
}
