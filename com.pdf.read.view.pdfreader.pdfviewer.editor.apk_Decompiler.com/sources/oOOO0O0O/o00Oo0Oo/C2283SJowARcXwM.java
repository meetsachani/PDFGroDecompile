package oOOO0O0O.o00OO0oO;

import oOOO0O0O.o00OO0o.C2261OooO0OO;

/* renamed from: oOOO0O0O.o00OO0oO.SJowARcXwM  reason: case insensitive filesystem */
public final class C2283SJowARcXwM extends C2261OooO0OO implements Comparable {
    /* access modifiers changed from: private */
    public long queuedInputBufferCount;

    public final int compareTo(Object obj) {
        C2283SJowARcXwM sJowARcXwM = (C2283SJowARcXwM) obj;
        if (eyd3OXAZgV(4) == sJowARcXwM.eyd3OXAZgV(4)) {
            long j = this.o0000Oo0 - sJowARcXwM.o0000Oo0;
            if (j == 0) {
                j = this.queuedInputBufferCount - sJowARcXwM.queuedInputBufferCount;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
        } else if (!eyd3OXAZgV(4)) {
            return -1;
        }
        return 1;
    }
}
