package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oo00O.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C8551BsUTWEAMAI {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _next$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _prev$volatile$FU;
    private volatile /* synthetic */ Object _next$volatile;
    private volatile /* synthetic */ Object _prev$volatile;

    static {
        Class<C8551BsUTWEAMAI> cls = C8551BsUTWEAMAI.class;
        Class<Object> cls2 = Object.class;
        _next$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next$volatile");
        _prev$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev$volatile");
    }

    public C8551BsUTWEAMAI(C8551BsUTWEAMAI bsUTWEAMAI) {
        this._prev$volatile = bsUTWEAMAI;
    }

    public static final Object HISPj7KHQ7(C8551BsUTWEAMAI bsUTWEAMAI) {
        bsUTWEAMAI.getClass();
        return _next$volatile$FU.get(bsUTWEAMAI);
    }

    public abstract boolean BsUTWEAMAI();

    public final C8551BsUTWEAMAI DxDJysLV5r() {
        return (C8551BsUTWEAMAI) _prev$volatile$FU.get(this);
    }

    public final boolean R7N8DF4OVS() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
        C8569OooOOOo HISPj7KHQ7 = C8552DxDJysLV5r.CLOSED;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, HISPj7KHQ7)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return false;
            }
        }
        return true;
    }

    public final boolean SJowARcXwM(C8566OooOOO oooOOO) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _next$volatile$FU;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, oooOOO)) {
            if (atomicReferenceFieldUpdater.get(this) != null) {
                return false;
            }
        }
        return true;
    }

    public final void Wja3o2vx62() {
        _prev$volatile$FU.set(this, (Object) null);
    }

    public final void cWbN6pumKk() {
        C8551BsUTWEAMAI eyd3OXAZgV;
        if (eyd3OXAZgV() != null) {
            while (true) {
                C8551BsUTWEAMAI DxDJysLV5r = DxDJysLV5r();
                while (DxDJysLV5r != null && DxDJysLV5r.BsUTWEAMAI()) {
                    DxDJysLV5r = (C8551BsUTWEAMAI) _prev$volatile$FU.get(DxDJysLV5r);
                }
                C8551BsUTWEAMAI eyd3OXAZgV2 = eyd3OXAZgV();
                C8255OooO0o0.OooOO0(eyd3OXAZgV2);
                while (eyd3OXAZgV2.BsUTWEAMAI() && (eyd3OXAZgV = eyd3OXAZgV2.eyd3OXAZgV()) != null) {
                    eyd3OXAZgV2 = eyd3OXAZgV;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _prev$volatile$FU;
                while (true) {
                    Object obj = atomicReferenceFieldUpdater.get(eyd3OXAZgV2);
                    C8551BsUTWEAMAI bsUTWEAMAI = ((C8551BsUTWEAMAI) obj) == null ? null : DxDJysLV5r;
                    while (true) {
                        if (atomicReferenceFieldUpdater.compareAndSet(eyd3OXAZgV2, obj, bsUTWEAMAI)) {
                            break;
                        } else if (atomicReferenceFieldUpdater.get(eyd3OXAZgV2) != obj) {
                        }
                    }
                }
                if (DxDJysLV5r != null) {
                    _next$volatile$FU.set(DxDJysLV5r, eyd3OXAZgV2);
                }
                if ((!eyd3OXAZgV2.BsUTWEAMAI() || eyd3OXAZgV2.eyd3OXAZgV() == null) && (DxDJysLV5r == null || !DxDJysLV5r.BsUTWEAMAI())) {
                    return;
                }
            }
        }
    }

    public final C8551BsUTWEAMAI eyd3OXAZgV() {
        Object obj = _next$volatile$FU.get(this);
        if (obj == C8552DxDJysLV5r.CLOSED) {
            return null;
        }
        return (C8551BsUTWEAMAI) obj;
    }
}
