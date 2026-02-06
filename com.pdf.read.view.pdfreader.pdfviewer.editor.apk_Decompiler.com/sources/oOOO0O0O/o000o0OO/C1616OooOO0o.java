package oOOO0O0O.o000o0OO;

import androidx.datastore.core.NativeSharedCounter;

/* renamed from: oOOO0O0O.o000o0OO.OooOO0o  reason: case insensitive filesystem */
public final class C1616OooOO0o {
    /* access modifiers changed from: private */
    public static final NativeSharedCounter nativeSharedCounter = new Object();
    private final long mappedAddress;

    public C1616OooOO0o(long j) {
        this.mappedAddress = j;
    }

    public final int Wja3o2vx62() {
        return nativeSharedCounter.nativeGetCounterValue(this.mappedAddress);
    }

    public final int eyd3OXAZgV() {
        return nativeSharedCounter.nativeIncrementAndGetCounterValue(this.mappedAddress);
    }
}
