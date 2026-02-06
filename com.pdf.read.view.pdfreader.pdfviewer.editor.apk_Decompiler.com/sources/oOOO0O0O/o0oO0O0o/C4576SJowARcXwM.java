package oOOO0O0O.o0Oo0O0O;

import oOOO0O0O.o0Oo0O0.C4562OooO0o0;

/* renamed from: oOOO0O0O.o0Oo0O0O.SJowARcXwM  reason: case insensitive filesystem */
public final class C4576SJowARcXwM extends C4562OooO0o0 implements Comparable {
    /* access modifiers changed from: private */
    public long queuedInputBufferCount;

    public final int compareTo(Object obj) {
        C4576SJowARcXwM sJowARcXwM = (C4576SJowARcXwM) obj;
        if (DxDJysLV5r(4) == sJowARcXwM.DxDJysLV5r(4)) {
            long j = this.o0000OOo - sJowARcXwM.o0000OOo;
            if (j == 0) {
                j = this.queuedInputBufferCount - sJowARcXwM.queuedInputBufferCount;
                if (j == 0) {
                    return 0;
                }
            }
            if (j <= 0) {
                return -1;
            }
        } else if (!DxDJysLV5r(4)) {
            return -1;
        }
        return 1;
    }
}
