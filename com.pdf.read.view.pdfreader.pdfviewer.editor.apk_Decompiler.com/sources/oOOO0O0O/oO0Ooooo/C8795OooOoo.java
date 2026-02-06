package oOOO0O0O.oO0oooOO;

import com.ironsource.a4;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oooOO.OooOoo  reason: case insensitive filesystem */
public abstract class C8795OooOoo {
    private static final int HASH_BUCKET_COUNT;
    @NotNull
    private static final C8796OooOoo0 LOCK = new C8796OooOoo0(new byte[0], 0, 0, false, false);
    private static final int MAX_SIZE = 65536;
    @NotNull
    private static final AtomicReference<C8796OooOoo0>[] hashBuckets;

    static {
        int highestOneBit = Integer.highestOneBit((Runtime.getRuntime().availableProcessors() * 2) - 1);
        HASH_BUCKET_COUNT = highestOneBit;
        AtomicReference<C8796OooOoo0>[] atomicReferenceArr = new AtomicReference[highestOneBit];
        for (int i = 0; i < highestOneBit; i++) {
            atomicReferenceArr[i] = new AtomicReference<>();
        }
        hashBuckets = atomicReferenceArr;
    }

    public static final void HISPj7KHQ7(C8796OooOoo0 oooOoo0) {
        AtomicReference<C8796OooOoo0> atomicReference;
        C8796OooOoo0 oooOoo02;
        C8796OooOoo0 andSet;
        C8255OooO0o0.OooOOO0(oooOoo0, a4.i);
        if (oooOoo0.R7N8DF4OVS != null || oooOoo0.cWbN6pumKk != null) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        } else if (!oooOoo0.DxDJysLV5r && (andSet = atomicReference.getAndSet(oooOoo02)) != (oooOoo02 = LOCK)) {
            int i = andSet != null ? andSet.eyd3OXAZgV : 0;
            if (i >= MAX_SIZE) {
                atomicReference.set(andSet);
                return;
            }
            oooOoo0.R7N8DF4OVS = andSet;
            oooOoo0.Wja3o2vx62 = 0;
            oooOoo0.eyd3OXAZgV = i + 8192;
            (atomicReference = hashBuckets[(int) (Thread.currentThread().getId() & (((long) HASH_BUCKET_COUNT) - 1))]).set(oooOoo0);
        }
    }

    public static final C8796OooOoo0 Wja3o2vx62() {
        AtomicReference<C8796OooOoo0> atomicReference = hashBuckets[(int) (Thread.currentThread().getId() & (((long) HASH_BUCKET_COUNT) - 1))];
        C8796OooOoo0 oooOoo0 = LOCK;
        C8796OooOoo0 andSet = atomicReference.getAndSet(oooOoo0);
        if (andSet == oooOoo0) {
            return new C8796OooOoo0();
        }
        if (andSet == null) {
            atomicReference.set((Object) null);
            return new C8796OooOoo0();
        }
        atomicReference.set(andSet.R7N8DF4OVS);
        andSet.R7N8DF4OVS = null;
        andSet.eyd3OXAZgV = 0;
        return andSet;
    }
}
