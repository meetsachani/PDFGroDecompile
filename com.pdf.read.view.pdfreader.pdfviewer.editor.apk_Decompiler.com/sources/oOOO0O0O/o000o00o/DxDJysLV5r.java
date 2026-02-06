package oOOO0O0O.o000O00O;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public final class DxDJysLV5r extends HISPj7KHQ7 {
    public final AtomicReferenceFieldUpdater BsUTWEAMAI;
    public final AtomicReferenceFieldUpdater DxDJysLV5r;
    public final AtomicReferenceFieldUpdater HISPj7KHQ7;
    public final AtomicReferenceFieldUpdater Wja3o2vx62;
    public final AtomicReferenceFieldUpdater eyd3OXAZgV;

    public DxDJysLV5r(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.HISPj7KHQ7 = atomicReferenceFieldUpdater;
        this.Wja3o2vx62 = atomicReferenceFieldUpdater2;
        this.eyd3OXAZgV = atomicReferenceFieldUpdater3;
        this.DxDJysLV5r = atomicReferenceFieldUpdater4;
        this.BsUTWEAMAI = atomicReferenceFieldUpdater5;
    }

    public final void BsUTWEAMAI(cWbN6pumKk cwbn6pumkk, Thread thread) {
        this.HISPj7KHQ7.lazySet(cwbn6pumkk, thread);
    }

    public final void DxDJysLV5r(cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        this.Wja3o2vx62.lazySet(cwbn6pumkk, cwbn6pumkk2);
    }

    public final boolean HISPj7KHQ7(SJowARcXwM sJowARcXwM, eyd3OXAZgV eyd3oxazgv, eyd3OXAZgV eyd3oxazgv2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.DxDJysLV5r;
            if (atomicReferenceFieldUpdater.compareAndSet(sJowARcXwM, eyd3oxazgv, eyd3oxazgv2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sJowARcXwM) == eyd3oxazgv);
        return false;
    }

    public final boolean Wja3o2vx62(SJowARcXwM sJowARcXwM, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.BsUTWEAMAI;
            if (atomicReferenceFieldUpdater.compareAndSet(sJowARcXwM, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sJowARcXwM) == obj);
        return false;
    }

    public final boolean eyd3OXAZgV(SJowARcXwM sJowARcXwM, cWbN6pumKk cwbn6pumkk, cWbN6pumKk cwbn6pumkk2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.eyd3OXAZgV;
            if (atomicReferenceFieldUpdater.compareAndSet(sJowARcXwM, cwbn6pumkk, cwbn6pumkk2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(sJowARcXwM) == cwbn6pumkk);
        return false;
    }
}
