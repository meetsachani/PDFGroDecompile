package oOOO0O0O.oO0oo00O;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* renamed from: oOOO0O0O.oO0oo00O.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C8579Wja3o2vx62 extends C8563OooOO0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _consensus$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(C8579Wja3o2vx62.class, Object.class, "_consensus$volatile");
    private volatile /* synthetic */ Object _consensus$volatile = C8553HISPj7KHQ7.HISPj7KHQ7;

    public final Object HISPj7KHQ7(Object obj) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _consensus$volatile$FU;
        Object obj2 = atomicReferenceFieldUpdater.get(this);
        C8569OooOOOo oooOOOo = C8553HISPj7KHQ7.HISPj7KHQ7;
        if (obj2 == oooOOOo) {
            Object eyd3OXAZgV = eyd3OXAZgV(obj);
            obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 == oooOOOo) {
                while (true) {
                    if (!atomicReferenceFieldUpdater.compareAndSet(this, oooOOOo, eyd3OXAZgV)) {
                        if (atomicReferenceFieldUpdater.get(this) != oooOOOo) {
                            obj2 = _consensus$volatile$FU.get(this);
                            break;
                        }
                    } else {
                        obj2 = eyd3OXAZgV;
                        break;
                    }
                }
            }
        }
        Wja3o2vx62(obj, obj2);
        return obj2;
    }

    public abstract void Wja3o2vx62(Object obj, Object obj2);

    public abstract Object eyd3OXAZgV(Object obj);
}
