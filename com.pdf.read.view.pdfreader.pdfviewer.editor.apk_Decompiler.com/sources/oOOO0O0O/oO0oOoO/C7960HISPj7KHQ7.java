package oOOO0O0O.oO0OoOO;

import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.oO0Oo00.C7897R7N8DF4OVS;

/* renamed from: oOOO0O0O.oO0OoOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7960HISPj7KHQ7 implements C7897R7N8DF4OVS {
    private static final Object HAS_NEXT = new Object();
    public static final int o0000o0O = Integer.getInteger("jctools.spsc.max.lookahead.step", 4096).intValue();
    public final int o0000OO;
    public final AtomicLong o0000OO0;
    public long o0000OOO;
    public final int o0000OOo;
    public final int o0000Oo;
    public AtomicReferenceArray o0000Oo0;
    public AtomicReferenceArray o0000OoO;
    public final AtomicLong o0000o0 = new AtomicLong();

    public C7960HISPj7KHQ7(int i) {
        AtomicLong atomicLong = new AtomicLong();
        this.o0000OO0 = atomicLong;
        int numberOfLeadingZeros = 1 << (32 - Integer.numberOfLeadingZeros(Math.max(8, i) - 1));
        int i2 = numberOfLeadingZeros - 1;
        AtomicReferenceArray atomicReferenceArray = new AtomicReferenceArray(numberOfLeadingZeros + 1);
        this.o0000Oo0 = atomicReferenceArray;
        this.o0000OOo = i2;
        this.o0000OO = Math.min(numberOfLeadingZeros / 4, o0000o0O);
        this.o0000OoO = atomicReferenceArray;
        this.o0000Oo = i2;
        this.o0000OOO = (long) (numberOfLeadingZeros - 2);
        atomicLong.lazySet(0);
    }

    public final boolean HISPj7KHQ7(Object obj, Object obj2) {
        AtomicReferenceArray atomicReferenceArray = this.o0000Oo0;
        AtomicLong atomicLong = this.o0000OO0;
        long j = atomicLong.get();
        long j2 = 2 + j;
        int i = this.o0000OOo;
        if (atomicReferenceArray.get(((int) j2) & i) == null) {
            int i2 = ((int) j) & i;
            atomicReferenceArray.lazySet(i2 + 1, obj2);
            atomicReferenceArray.lazySet(i2, obj);
            atomicLong.lazySet(j2);
        } else {
            AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
            this.o0000Oo0 = atomicReferenceArray2;
            int i3 = ((int) j) & i;
            atomicReferenceArray2.lazySet(i3 + 1, obj2);
            atomicReferenceArray2.lazySet(i3, obj);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i3, HAS_NEXT);
            atomicLong.lazySet(j2);
        }
        return true;
    }

    public final void clear() {
        while (true) {
            if (poll() == null && isEmpty()) {
                return;
            }
        }
    }

    public final boolean isEmpty() {
        return this.o0000OO0.get() == this.o0000o0.get();
    }

    public final boolean offer(Object obj) {
        if (obj != null) {
            AtomicReferenceArray atomicReferenceArray = this.o0000Oo0;
            AtomicLong atomicLong = this.o0000OO0;
            long j = atomicLong.get();
            int i = this.o0000OOo;
            int i2 = ((int) j) & i;
            if (j < this.o0000OOO) {
                atomicReferenceArray.lazySet(i2, obj);
                atomicLong.lazySet(j + 1);
                return true;
            }
            long j2 = ((long) this.o0000OO) + j;
            if (atomicReferenceArray.get(((int) j2) & i) == null) {
                this.o0000OOO = j2 - 1;
                atomicReferenceArray.lazySet(i2, obj);
                atomicLong.lazySet(j + 1);
                return true;
            }
            long j3 = j + 1;
            if (atomicReferenceArray.get(((int) j3) & i) == null) {
                atomicReferenceArray.lazySet(i2, obj);
                atomicLong.lazySet(j3);
                return true;
            }
            AtomicReferenceArray atomicReferenceArray2 = new AtomicReferenceArray(atomicReferenceArray.length());
            this.o0000Oo0 = atomicReferenceArray2;
            this.o0000OOO = (j + ((long) i)) - 1;
            atomicReferenceArray2.lazySet(i2, obj);
            atomicReferenceArray.lazySet(atomicReferenceArray.length() - 1, atomicReferenceArray2);
            atomicReferenceArray.lazySet(i2, HAS_NEXT);
            atomicLong.lazySet(j3);
            return true;
        }
        throw new NullPointerException("Null is not a valid element");
    }

    public final Object peek() {
        AtomicReferenceArray atomicReferenceArray = this.o0000OoO;
        int i = this.o0000Oo;
        int i2 = ((int) this.o0000o0.get()) & i;
        Object obj = atomicReferenceArray.get(i2);
        if (obj != HAS_NEXT) {
            return obj;
        }
        int i3 = i + 1;
        AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
        atomicReferenceArray.lazySet(i3, (Object) null);
        this.o0000OoO = atomicReferenceArray2;
        return atomicReferenceArray2.get(i2);
    }

    public final Object poll() {
        AtomicReferenceArray atomicReferenceArray = this.o0000OoO;
        AtomicLong atomicLong = this.o0000o0;
        long j = atomicLong.get();
        int i = this.o0000Oo;
        int i2 = ((int) j) & i;
        Object obj = atomicReferenceArray.get(i2);
        boolean z = obj == HAS_NEXT;
        if (obj != null && !z) {
            atomicReferenceArray.lazySet(i2, (Object) null);
            atomicLong.lazySet(j + 1);
            return obj;
        } else if (!z) {
            return null;
        } else {
            int i3 = i + 1;
            AtomicReferenceArray atomicReferenceArray2 = (AtomicReferenceArray) atomicReferenceArray.get(i3);
            atomicReferenceArray.lazySet(i3, (Object) null);
            this.o0000OoO = atomicReferenceArray2;
            Object obj2 = atomicReferenceArray2.get(i2);
            if (obj2 != null) {
                atomicReferenceArray2.lazySet(i2, (Object) null);
                atomicLong.lazySet(j + 1);
            }
            return obj2;
        }
    }
}
