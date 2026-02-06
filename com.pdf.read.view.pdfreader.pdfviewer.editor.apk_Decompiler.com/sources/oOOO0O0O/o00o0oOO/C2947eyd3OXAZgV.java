package oOOO0O0O.o00o0oOo;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00o0oOo.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C2947eyd3OXAZgV extends C8368OooOo0o {
    public final AtomicReferenceFieldUpdater BsUTWEAMAI;
    public final AtomicReferenceFieldUpdater DxDJysLV5r;
    public final AtomicReferenceFieldUpdater HISPj7KHQ7;
    public final AtomicReferenceFieldUpdater Wja3o2vx62;
    public final AtomicReferenceFieldUpdater eyd3OXAZgV;

    public C2947eyd3OXAZgV(AtomicReferenceFieldUpdater atomicReferenceFieldUpdater, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater4, AtomicReferenceFieldUpdater atomicReferenceFieldUpdater5) {
        this.HISPj7KHQ7 = atomicReferenceFieldUpdater;
        this.Wja3o2vx62 = atomicReferenceFieldUpdater2;
        this.eyd3OXAZgV = atomicReferenceFieldUpdater3;
        this.DxDJysLV5r = atomicReferenceFieldUpdater4;
        this.BsUTWEAMAI = atomicReferenceFieldUpdater5;
    }

    public final boolean OooOO0O(C2946cWbN6pumKk cwbn6pumkk, C2945Wja3o2vx62 wja3o2vx62, C2945Wja3o2vx62 wja3o2vx622) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.DxDJysLV5r;
            if (atomicReferenceFieldUpdater.compareAndSet(cwbn6pumkk, wja3o2vx62, wja3o2vx622)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(cwbn6pumkk) == wja3o2vx62);
        return false;
    }

    public final boolean OooOO0o(C2946cWbN6pumKk cwbn6pumkk, Object obj, Object obj2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.BsUTWEAMAI;
            if (atomicReferenceFieldUpdater.compareAndSet(cwbn6pumkk, obj, obj2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(cwbn6pumkk) == obj);
        return false;
    }

    public final boolean OooOOO0(C2946cWbN6pumKk cwbn6pumkk, C2944R7N8DF4OVS r7n8df4ovs, C2944R7N8DF4OVS r7n8df4ovs2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        do {
            atomicReferenceFieldUpdater = this.eyd3OXAZgV;
            if (atomicReferenceFieldUpdater.compareAndSet(cwbn6pumkk, r7n8df4ovs, r7n8df4ovs2)) {
                return true;
            }
        } while (atomicReferenceFieldUpdater.get(cwbn6pumkk) == r7n8df4ovs);
        return false;
    }

    public final void OoooOO0(C2944R7N8DF4OVS r7n8df4ovs, C2944R7N8DF4OVS r7n8df4ovs2) {
        this.Wja3o2vx62.lazySet(r7n8df4ovs, r7n8df4ovs2);
    }

    public final void o000oOoO(C2944R7N8DF4OVS r7n8df4ovs, Thread thread) {
        this.HISPj7KHQ7.lazySet(r7n8df4ovs, thread);
    }
}
