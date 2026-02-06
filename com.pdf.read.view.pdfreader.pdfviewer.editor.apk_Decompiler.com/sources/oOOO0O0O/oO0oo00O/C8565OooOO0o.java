package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oO0oo0.C8547Wja3o2vx62;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo00O.OooOO0o  reason: case insensitive filesystem */
public final class C8565OooOO0o {
    @NotNull
    private volatile AtomicReferenceArray<Object> array;

    public C8565OooOO0o(int i) {
        this.array = new AtomicReferenceArray<>(i);
    }

    public final int HISPj7KHQ7() {
        return this.array.length();
    }

    public final Object Wja3o2vx62(int i) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        if (i < atomicReferenceArray.length()) {
            return atomicReferenceArray.get(i);
        }
        return null;
    }

    public final void eyd3OXAZgV(int i, C8547Wja3o2vx62 wja3o2vx62) {
        AtomicReferenceArray<Object> atomicReferenceArray = this.array;
        int length = atomicReferenceArray.length();
        if (i < length) {
            atomicReferenceArray.set(i, wja3o2vx62);
            return;
        }
        int i2 = i + 1;
        int i3 = length * 2;
        if (i2 < i3) {
            i2 = i3;
        }
        AtomicReferenceArray<Object> atomicReferenceArray2 = new AtomicReferenceArray<>(i2);
        for (int i4 = 0; i4 < length; i4++) {
            atomicReferenceArray2.set(i4, atomicReferenceArray.get(i4));
        }
        atomicReferenceArray2.set(i, wja3o2vx62);
        this.array = atomicReferenceArray2;
    }
}
