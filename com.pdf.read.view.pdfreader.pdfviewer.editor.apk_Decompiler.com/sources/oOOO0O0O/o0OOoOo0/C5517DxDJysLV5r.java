package oOOO0O0O.o0Ooooo0;

import com.google.common.util.concurrent.Wja3o2vx62;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: oOOO0O0O.o0Ooooo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5517DxDJysLV5r extends C5518HISPj7KHQ7 {
    public final AtomicReferenceFieldUpdater BsUTWEAMAI;
    public final AtomicReferenceFieldUpdater DxDJysLV5r;
    public final AtomicReferenceFieldUpdater HISPj7KHQ7;
    public final AtomicReferenceFieldUpdater Wja3o2vx62;
    public final AtomicReferenceFieldUpdater eyd3OXAZgV;

    public C5517DxDJysLV5r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.HISPj7KHQ7 = atomicReferenceFieldUpdater;
        this.Wja3o2vx62 = atomicReferenceFieldUpdater2;
        this.eyd3OXAZgV = atomicReferenceFieldUpdater3;
        this.DxDJysLV5r = atomicReferenceFieldUpdater4;
        this.BsUTWEAMAI = atomicReferenceFieldUpdater5;
    }

    public final C5520OooO0O0 BsUTWEAMAI(Wja3o2vx62 wja3o2vx62) {
        return (C5520OooO0O0) this.eyd3OXAZgV.getAndSet(wja3o2vx62, C5520OooO0O0.eyd3OXAZgV);
    }

    public final C5549eyd3OXAZgV DxDJysLV5r(Wja3o2vx62 wja3o2vx62) {
        return (C5549eyd3OXAZgV) this.DxDJysLV5r.getAndSet(wja3o2vx62, C5549eyd3OXAZgV.DxDJysLV5r);
    }

    public final boolean HISPj7KHQ7(Wja3o2vx62 wja3o2vx62, C5549eyd3OXAZgV eyd3oxazgv, C5549eyd3OXAZgV eyd3oxazgv2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.DxDJysLV5r;
            if (atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, eyd3oxazgv, eyd3oxazgv2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(wja3o2vx62) == eyd3oxazgv);
        return false;
    }

    public final void R7N8DF4OVS(C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        this.Wja3o2vx62.lazySet(oooO0O0, oooO0O02);
    }

    public final boolean Wja3o2vx62(Wja3o2vx62 wja3o2vx62, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.BsUTWEAMAI;
            if (atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(wja3o2vx62) == obj);
        return false;
    }

    public final void cWbN6pumKk(C5520OooO0O0 oooO0O0, Thread thread) {
        this.HISPj7KHQ7.lazySet(oooO0O0, thread);
    }

    public final boolean eyd3OXAZgV(Wja3o2vx62 wja3o2vx62, C5520OooO0O0 oooO0O0, C5520OooO0O0 oooO0O02) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.eyd3OXAZgV;
            if (atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, oooO0O0, oooO0O02)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(wja3o2vx62) == oooO0O0);
        return false;
    }
}
