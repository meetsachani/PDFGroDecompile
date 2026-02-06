package io.ktor.utils.io.pool;

import com.ironsource.m5;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public abstract class HISPj7KHQ7 implements BsUTWEAMAI {
    @NotNull
    private static final AtomicLongFieldUpdater<HISPj7KHQ7> Top;
    private final int capacity;
    @NotNull
    private final AtomicReferenceArray<Object> instances;
    private final int maxIndex;
    @NotNull
    private final int[] next;
    private final int shift;
    /* access modifiers changed from: private */
    public volatile long top;

    static {
        AtomicLongFieldUpdater<HISPj7KHQ7> newUpdater = AtomicLongFieldUpdater.newUpdater(HISPj7KHQ7.class, DefaultPool$Companion$Top$1.INSTANCE.getName());
        C8255OooO0o0.OooOO0o(newUpdater, "newUpdater(Owner::class.java, p.name)");
        Top = newUpdater;
    }

    public HISPj7KHQ7(int i) {
        this.capacity = i;
        if (i <= 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "capacity should be positive but it is ").toString());
        } else if (i <= 536870911) {
            int highestOneBit = Integer.highestOneBit((i * 4) - 1) * 2;
            this.maxIndex = highestOneBit;
            this.shift = Integer.numberOfLeadingZeros(highestOneBit) + 1;
            this.instances = new AtomicReferenceArray<>(highestOneBit + 1);
            this.next = new int[(highestOneBit + 1)];
        } else {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "capacity should be less or equal to 536870911 but it is ").toString());
        }
    }

    public Object DxDJysLV5r(Object obj) {
        return obj;
    }

    public void OooO0O0(Object obj) {
        C8255OooO0o0.OooOOO0(obj, m5.p);
    }

    public abstract Object OooO0oo();

    /* JADX WARNING: Removed duplicated region for block: B:0:0x0000 A[LOOP_START, MTH_ENTER_BLOCK] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object OooOOO() {
        /*
            r10 = this;
        L_0x0000:
            long r2 = r10.top
            r0 = 0
            int r0 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            r1 = 0
            if (r0 != 0) goto L_0x000a
            goto L_0x002d
        L_0x000a:
            r0 = 32
            long r4 = r2 >> r0
            r6 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r6
            r8 = 1
            long r4 = r4 + r8
            long r6 = r6 & r2
            int r6 = (int) r6
            if (r6 != 0) goto L_0x001c
            goto L_0x002d
        L_0x001c:
            int[] r1 = r10.next
            r1 = r1[r6]
            long r4 = r4 << r0
            long r0 = (long) r1
            long r4 = r4 | r0
            java.util.concurrent.atomic.AtomicLongFieldUpdater<io.ktor.utils.io.pool.HISPj7KHQ7> r0 = Top
            r1 = r10
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L_0x0000
            r1 = r6
        L_0x002d:
            r0 = 0
            if (r1 != 0) goto L_0x0031
            goto L_0x0037
        L_0x0031:
            java.util.concurrent.atomic.AtomicReferenceArray<java.lang.Object> r2 = r10.instances
            java.lang.Object r0 = r2.getAndSet(r1, r0)
        L_0x0037:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.utils.io.pool.HISPj7KHQ7.OooOOO():java.lang.Object");
    }

    public void OooOOOo(Object obj) {
        C8255OooO0o0.OooOOO0(obj, m5.p);
    }

    public final Object OooooO0() {
        Object OooOOO = OooOOO();
        return OooOOO != null ? DxDJysLV5r(OooOOO) : OooO0oo();
    }

    public final void OyIbF7L6XB() {
        while (true) {
            Object OooOOO = OooOOO();
            if (OooOOO != null) {
                OooO0O0(OooOOO);
            } else {
                return;
            }
        }
    }

    public final void close() {
        OyIbF7L6XB();
    }

    public final void o00000O0(Object obj) {
        long j;
        long j2;
        C8255OooO0o0.OooOOO0(obj, m5.p);
        OooOOOo(obj);
        int identityHashCode = ((System.identityHashCode(obj) * -1640531527) >>> this.shift) + 1;
        int i = 0;
        while (i < 8) {
            AtomicReferenceArray<Object> atomicReferenceArray = this.instances;
            while (!atomicReferenceArray.compareAndSet(identityHashCode, (Object) null, obj)) {
                if (atomicReferenceArray.get(identityHashCode) != null) {
                    identityHashCode--;
                    if (identityHashCode == 0) {
                        identityHashCode = this.maxIndex;
                    }
                    i++;
                }
            }
            if (identityHashCode > 0) {
                do {
                    j = this.top;
                    j2 = ((((j >> 32) & 4294967295L) + 1) << 32) | ((long) identityHashCode);
                    this.next[identityHashCode] = (int) (4294967295L & j);
                } while (!Top.compareAndSet(this, j, j2));
                return;
            }
            throw new IllegalArgumentException("index should be positive".toString());
        }
        OooO0O0(obj);
    }
}
