package kotlinx.coroutines.internal;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0oOoO0.C8404OoooooO;
import oOOO0O0O.oO0oOoO0.o00Oo0;
import oOOO0O0O.oO0oo00O.C8563OooOO0;
import oOOO0O0O.oO0oo00O.C8564OooOO0O;

public class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater _next$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _prev$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _removedRef$volatile$FU;
    private volatile /* synthetic */ Object _next$volatile = this;
    private volatile /* synthetic */ Object _prev$volatile = this;
    private volatile /* synthetic */ Object _removedRef$volatile;

    static {
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        Class<Object> cls2 = Object.class;
        _next$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next$volatile");
        _prev$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev$volatile");
        _removedRef$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_removedRef$volatile");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0040, code lost:
        r5 = ((oOOO0O0O.oO0oo00O.C8564OooOO0O) r5).HISPj7KHQ7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0048, code lost:
        if (r4.compareAndSet(r3, r2, r5) == false) goto L_0x004c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0050, code lost:
        if (r4.get(r3) == r2) goto L_0x0044;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final kotlinx.coroutines.internal.HISPj7KHQ7 BsUTWEAMAI() {
        /*
            r8 = this;
        L_0x0000:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r0 = _prev$volatile$FU
            java.lang.Object r0 = r0.get(r8)
            kotlinx.coroutines.internal.HISPj7KHQ7 r0 = (kotlinx.coroutines.internal.HISPj7KHQ7) r0
            r1 = 0
            r2 = r0
        L_0x000a:
            r3 = r1
        L_0x000b:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _next$volatile$FU
            java.lang.Object r5 = r4.get(r2)
            if (r5 != r8) goto L_0x0026
            if (r0 != r2) goto L_0x0016
            return r2
        L_0x0016:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r6 = _prev$volatile$FU
        L_0x0018:
            boolean r1 = r6.compareAndSet(r8, r0, r2)
            if (r1 == 0) goto L_0x001f
            return r2
        L_0x001f:
            java.lang.Object r1 = r6.get(r8)
            if (r1 == r0) goto L_0x0018
            goto L_0x0000
        L_0x0026:
            boolean r6 = r8.OooO00o()
            if (r6 == 0) goto L_0x002d
            return r1
        L_0x002d:
            if (r5 != 0) goto L_0x0030
            return r2
        L_0x0030:
            boolean r6 = r5 instanceof oOOO0O0O.oO0oo00O.C8563OooOO0
            if (r6 == 0) goto L_0x003a
            oOOO0O0O.oO0oo00O.OooOO0 r5 = (oOOO0O0O.oO0oo00O.C8563OooOO0) r5
            r5.HISPj7KHQ7(r2)
            goto L_0x0000
        L_0x003a:
            boolean r6 = r5 instanceof oOOO0O0O.oO0oo00O.C8564OooOO0O
            if (r6 == 0) goto L_0x005c
            if (r3 == 0) goto L_0x0053
            oOOO0O0O.oO0oo00O.OooOO0O r5 = (oOOO0O0O.oO0oo00O.C8564OooOO0O) r5
            kotlinx.coroutines.internal.HISPj7KHQ7 r5 = r5.HISPj7KHQ7
        L_0x0044:
            boolean r6 = r4.compareAndSet(r3, r2, r5)
            if (r6 == 0) goto L_0x004c
            r2 = r3
            goto L_0x000a
        L_0x004c:
            java.lang.Object r6 = r4.get(r3)
            if (r6 == r2) goto L_0x0044
            goto L_0x0000
        L_0x0053:
            java.util.concurrent.atomic.AtomicReferenceFieldUpdater r4 = _prev$volatile$FU
            java.lang.Object r2 = r4.get(r2)
            kotlinx.coroutines.internal.HISPj7KHQ7 r2 = (kotlinx.coroutines.internal.HISPj7KHQ7) r2
            goto L_0x000b
        L_0x005c:
            java.lang.String r3 = "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r5, r3)
            r3 = r5
            kotlinx.coroutines.internal.HISPj7KHQ7 r3 = (kotlinx.coroutines.internal.HISPj7KHQ7) r3
            r7 = r3
            r3 = r2
            r2 = r7
            goto L_0x000b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.internal.HISPj7KHQ7.BsUTWEAMAI():kotlinx.coroutines.internal.HISPj7KHQ7");
    }

    public final void DxDJysLV5r(o00Oo0 o00oo0) {
        _prev$volatile$FU.set(o00oo0, this);
        _next$volatile$FU.set(o00oo0, this);
        while (cWbN6pumKk() == this) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, this, o00oo0)) {
                    o00oo0.R7N8DF4OVS(this);
                    return;
                } else if (atomicReferenceFieldUpdater.get(this) != this) {
                }
            }
        }
    }

    public boolean OooO00o() {
        return cWbN6pumKk() instanceof C8564OooOO0O;
    }

    public final void OooO0O0() {
        while (true) {
            Object cWbN6pumKk = cWbN6pumKk();
            if (cWbN6pumKk instanceof C8564OooOO0O) {
                HISPj7KHQ7 hISPj7KHQ7 = ((C8564OooOO0O) cWbN6pumKk).HISPj7KHQ7;
                return;
            } else if (cWbN6pumKk == this) {
                HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) cWbN6pumKk;
                return;
            } else {
                C8255OooO0o0.OooOO0O(cWbN6pumKk, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                HISPj7KHQ7 hISPj7KHQ73 = (HISPj7KHQ7) cWbN6pumKk;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _removedRef$volatile$FU;
                C8564OooOO0O oooOO0O = (C8564OooOO0O) atomicReferenceFieldUpdater.get(hISPj7KHQ73);
                if (oooOO0O == null) {
                    oooOO0O = new C8564OooOO0O(hISPj7KHQ73);
                    atomicReferenceFieldUpdater.set(hISPj7KHQ73, oooOO0O);
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _next$volatile$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, cWbN6pumKk, oooOO0O)) {
                        hISPj7KHQ73.BsUTWEAMAI();
                        return;
                    } else if (atomicReferenceFieldUpdater2.get(this) != cWbN6pumKk) {
                    }
                }
            }
        }
    }

    public final int OooO0OO(HISPj7KHQ7 hISPj7KHQ7, HISPj7KHQ7 hISPj7KHQ72, C8404OoooooO ooooooO) {
        _prev$volatile$FU.set(hISPj7KHQ7, this);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
        atomicReferenceFieldUpdater.set(hISPj7KHQ7, hISPj7KHQ72);
        ooooooO.Wja3o2vx62 = hISPj7KHQ72;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, hISPj7KHQ72, ooooooO)) {
            if (atomicReferenceFieldUpdater.get(this) != hISPj7KHQ72) {
                return 0;
            }
        }
        return ooooooO.HISPj7KHQ7(this) == null ? 1 : 2;
    }

    public final HISPj7KHQ7 OyIbF7L6XB() {
        HISPj7KHQ7 BsUTWEAMAI = BsUTWEAMAI();
        if (BsUTWEAMAI == null) {
            Object obj = _prev$volatile$FU.get(this);
            while (true) {
                BsUTWEAMAI = (HISPj7KHQ7) obj;
                if (!BsUTWEAMAI.OooO00o()) {
                    break;
                }
                obj = _prev$volatile$FU.get(BsUTWEAMAI);
            }
        }
        return BsUTWEAMAI;
    }

    public final void R7N8DF4OVS(HISPj7KHQ7 hISPj7KHQ7) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _prev$volatile$FU;
        while (true) {
            HISPj7KHQ7 hISPj7KHQ72 = (HISPj7KHQ7) atomicReferenceFieldUpdater.get(hISPj7KHQ7);
            if (cWbN6pumKk() == hISPj7KHQ7) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = _prev$volatile$FU;
                while (true) {
                    if (atomicReferenceFieldUpdater2.compareAndSet(hISPj7KHQ7, hISPj7KHQ72, this)) {
                        if (OooO00o()) {
                            hISPj7KHQ7.BsUTWEAMAI();
                            return;
                        }
                        return;
                    } else if (atomicReferenceFieldUpdater2.get(hISPj7KHQ7) != hISPj7KHQ72) {
                    }
                }
            } else {
                return;
            }
        }
    }

    public final HISPj7KHQ7 SJowARcXwM() {
        HISPj7KHQ7 hISPj7KHQ7;
        Object cWbN6pumKk = cWbN6pumKk();
        C8564OooOO0O oooOO0O = cWbN6pumKk instanceof C8564OooOO0O ? (C8564OooOO0O) cWbN6pumKk : null;
        if (oooOO0O != null && (hISPj7KHQ7 = oooOO0O.HISPj7KHQ7) != null) {
            return hISPj7KHQ7;
        }
        C8255OooO0o0.OooOO0O(cWbN6pumKk, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        return (HISPj7KHQ7) cWbN6pumKk;
    }

    public final Object cWbN6pumKk() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
        while (true) {
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof C8563OooOO0)) {
                return obj;
            }
            ((C8563OooOO0) obj).HISPj7KHQ7(this);
        }
    }

    public String toString() {
        return new LockFreeLinkedListNode$toString$1(this) + '@' + C8368OooOo0o.OooOooo(this);
    }
}
