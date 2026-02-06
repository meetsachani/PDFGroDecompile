package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: oOOO0O0O.oO0oo00O.OooO0o  reason: case insensitive filesystem */
public final class C8559OooO0o {
    public static final C8569OooOOOo HISPj7KHQ7 = new C8569OooOOOo("REMOVE_FROZEN");
    private static final /* synthetic */ AtomicReferenceFieldUpdater _next$volatile$FU;
    private static final /* synthetic */ AtomicLongFieldUpdater _state$volatile$FU;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ long _state$volatile;
    private final /* synthetic */ AtomicReferenceArray array;
    private final int capacity;
    private final int mask;
    private final boolean singleConsumer;

    static {
        Class<C8559OooO0o> cls = C8559OooO0o.class;
        _next$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "_next$volatile");
        _state$volatile$FU = AtomicLongFieldUpdater.newUpdater(cls, "_state$volatile");
    }

    public C8559OooO0o(int i, boolean z) {
        this.capacity = i;
        this.singleConsumer = z;
        int i2 = i - 1;
        this.mask = i2;
        this.array = new AtomicReferenceArray(i);
        if (i2 > 1073741823) {
            throw new IllegalStateException("Check failed.".toString());
        } else if ((i & i2) != 0) {
            throw new IllegalStateException("Check failed.".toString());
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x006e A[LOOP:3: B:18:0x006e->B:21:0x007a, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final oOOO0O0O.oO0oo00O.C8559OooO0o BsUTWEAMAI() {
        /*
            r10 = this;
            java.util.concurrent.atomic.AtomicLongFieldUpdater r6 = _state$volatile$FU
        L_0x0002:
            long r2 = r6.get(r10)
            r0 = 1152921504606846976(0x1000000000000000, double:1.2882297539194267E-231)
            long r4 = r2 & r0
            r7 = 0
            int r4 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r4 == 0) goto L_0x0011
            goto L_0x001d
        L_0x0011:
            long r7 = r2 | r0
            r0 = r6
            r1 = r10
            r4 = r7
            boolean r0 = r0.compareAndSet(r1, r2, r4)
            if (r0 == 0) goto L_0x0002
            r2 = r7
        L_0x001d:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _next$volatile$FU
        L_0x001f:
            java.lang.Object r1 = r0.get(r10)
            oOOO0O0O.oO0oo00O.OooO0o r1 = (oOOO0O0O.oO0oo00O.C8559OooO0o) r1
            if (r1 == 0) goto L_0x0028
            return r1
        L_0x0028:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r1 = _next$volatile$FU
            oOOO0O0O.oO0oo00O.OooO0o r4 = new oOOO0O0O.oO0oo00O.OooO0o
            int r5 = r10.capacity
            int r5 = r5 * 2
            boolean r6 = r10.singleConsumer
            r4.<init>(r5, r6)
            r5 = 1073741823(0x3fffffff, double:5.304989472E-315)
            long r5 = r5 & r2
            int r5 = (int) r5
            r6 = 1152921503533105152(0xfffffffc0000000, double:1.2882296003504729E-231)
            long r6 = r6 & r2
            r8 = 30
            long r6 = r6 >> r8
            int r6 = (int) r6
        L_0x0044:
            int r7 = r10.mask
            r8 = r5 & r7
            r7 = r7 & r6
            if (r8 == r7) goto L_0x0063
            java.util.concurrent.atomic.AtomicReferenceArray r7 = r10.array
            java.lang.Object r7 = r7.get(r8)
            if (r7 != 0) goto L_0x0058
            oOOO0O0O.oO0oo00O.OooO0o0 r7 = new oOOO0O0O.oO0oo00O.OooO0o0
            r7.<init>(r5)
        L_0x0058:
            java.util.concurrent.atomic.AtomicReferenceArray r8 = r4.array
            int r9 = r4.mask
            r9 = r9 & r5
            r8.set(r9, r7)
            int r5 = r5 + 1
            goto L_0x0044
        L_0x0063:
            java.util.concurrent.atomic.AtomicLongFieldUpdater r5 = _state$volatile$FU
            r6 = -1152921504606846977(0xefffffffffffffff, double:-3.1050361846014175E231)
            long r6 = r6 & r2
            r5.set(r4, r6)
        L_0x006e:
            r5 = 0
            boolean r5 = r1.compareAndSet(r10, r5, r4)
            if (r5 == 0) goto L_0x0076
            goto L_0x001f
        L_0x0076:
            java.lang.Object r5 = r1.get(r10)
            if (r5 == 0) goto L_0x006e
            goto L_0x001f
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO0oo00O.C8559OooO0o.BsUTWEAMAI():oOOO0O0O.oO0oo00O.OooO0o");
    }

    public final boolean DxDJysLV5r() {
        long j = _state$volatile$FU.get(this);
        return ((int) (1073741823 & j)) == ((int) ((j & 1152921503533105152L) >> 30));
    }

    public final int HISPj7KHQ7(Object obj) {
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            if ((3458764513820540928L & j) != 0) {
                return (2305843009213693952L & j) != 0 ? 2 : 1;
            }
            int i = (int) (1073741823 & j);
            int i2 = (int) ((1152921503533105152L & j) >> 30);
            int i3 = this.mask;
            if (((i2 + 2) & i3) == (i & i3)) {
                return 1;
            }
            if (this.singleConsumer || this.array.get(i2 & i3) == null) {
                if (_state$volatile$FU.compareAndSet(this, j, (-1152921503533105153L & j) | (((long) ((i2 + 1) & 1073741823)) << 30))) {
                    this.array.set(i2 & i3, obj);
                    C8559OooO0o oooO0o = this;
                    while ((_state$volatile$FU.get(oooO0o) & 1152921504606846976L) != 0) {
                        oooO0o = oooO0o.BsUTWEAMAI();
                        Object obj2 = oooO0o.array.get(oooO0o.mask & i2);
                        if (!(obj2 instanceof C8560OooO0o0) || ((C8560OooO0o0) obj2).HISPj7KHQ7 != i2) {
                            oooO0o = null;
                            continue;
                        } else {
                            oooO0o.array.set(oooO0o.mask & i2, obj);
                            continue;
                        }
                        if (oooO0o == null) {
                            return 0;
                        }
                    }
                    return 0;
                }
            } else {
                int i4 = this.capacity;
                if (i4 < 1024 || ((i2 - i) & 1073741823) > (i4 >> 1)) {
                    return 1;
                }
            }
        }
        return 1;
    }

    public final Object R7N8DF4OVS() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        while (true) {
            long j = atomicLongFieldUpdater.get(this);
            if ((j & 1152921504606846976L) != 0) {
                return HISPj7KHQ7;
            }
            int i = (int) (j & 1073741823);
            int i2 = this.mask;
            int i3 = ((int) ((1152921503533105152L & j) >> 30)) & i2;
            int i4 = i2 & i;
            if (i3 == i4) {
                return null;
            }
            Object obj = this.array.get(i4);
            if (obj == null) {
                if (this.singleConsumer) {
                    return null;
                }
            } else if (obj instanceof C8560OooO0o0) {
                return null;
            } else {
                long j2 = (long) ((i + 1) & 1073741823);
                Object obj2 = obj;
                if (_state$volatile$FU.compareAndSet(this, j, (j & -1073741824) | j2)) {
                    this.array.set(this.mask & i, (Object) null);
                    return obj2;
                } else if (this.singleConsumer) {
                    C8559OooO0o oooO0o = this;
                    do {
                        AtomicLongFieldUpdater atomicLongFieldUpdater2 = _state$volatile$FU;
                        while (true) {
                            long j3 = atomicLongFieldUpdater2.get(oooO0o);
                            int i5 = (int) (j3 & 1073741823);
                            if ((j3 & 1152921504606846976L) == 0) {
                                if (_state$volatile$FU.compareAndSet(oooO0o, j3, (j3 & -1073741824) | j2)) {
                                    oooO0o.array.set(oooO0o.mask & i5, (Object) null);
                                    oooO0o = null;
                                    continue;
                                    break;
                                }
                            } else {
                                oooO0o = oooO0o.BsUTWEAMAI();
                                continue;
                                break;
                            }
                        }
                    } while (oooO0o != null);
                    return obj2;
                }
            }
        }
    }

    public final boolean Wja3o2vx62() {
        long j;
        AtomicLongFieldUpdater atomicLongFieldUpdater = _state$volatile$FU;
        do {
            j = atomicLongFieldUpdater.get(this);
            if ((j & 2305843009213693952L) != 0) {
                return true;
            }
            if ((1152921504606846976L & j) != 0) {
                return false;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j, j | 2305843009213693952L));
        return true;
    }

    public final int eyd3OXAZgV() {
        long j = _state$volatile$FU.get(this);
        return (((int) ((j & 1152921503533105152L) >> 30)) - ((int) (1073741823 & j))) & 1073741823;
    }
}
