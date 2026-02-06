package kotlinx.coroutines.debug.internal;

import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oO0.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoOo.C8425BsUTWEAMAI;
import oOOO0O0O.oO0oOoOo.C8426DxDJysLV5r;
import oOOO0O0O.oO0oOoOo.C8428OooO00o;
import oOOO0O0O.oO0oOoOo.C8434Wja3o2vx62;
import org.jetbrains.annotations.Nullable;

public final class HISPj7KHQ7 extends OooO0O0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _size$volatile$FU;
    /* access modifiers changed from: private */
    public static final /* synthetic */ AtomicReferenceFieldUpdater core$volatile$FU;
    private volatile /* synthetic */ int _size$volatile;
    private volatile /* synthetic */ Object core$volatile = new C8434Wja3o2vx62(this, 16);
    /* access modifiers changed from: private */
    @Nullable
    public final ReferenceQueue<Object> weakRefQueue;

    static {
        Class<HISPj7KHQ7> cls = HISPj7KHQ7.class;
        _size$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_size$volatile");
        core$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, Object.class, "core$volatile");
    }

    public HISPj7KHQ7(boolean z) {
        this.weakRefQueue = z ? new ReferenceQueue<>() : null;
    }

    public static final void cWbN6pumKk(HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        _size$volatile$FU.decrementAndGet(hISPj7KHQ7);
    }

    public final int BsUTWEAMAI() {
        return _size$volatile$FU.get(this);
    }

    public final Set DxDJysLV5r() {
        return new C8426DxDJysLV5r(this, ConcurrentWeakMap$keys$1.INSTANCE);
    }

    public final Set HISPj7KHQ7() {
        return new C8426DxDJysLV5r(this, ConcurrentWeakMap$entries$1.INSTANCE);
    }

    public final synchronized Object OooO0O0(Object obj, Object obj2) {
        Object R7N8DF4OVS;
        C8434Wja3o2vx62 wja3o2vx62 = (C8434Wja3o2vx62) core$volatile$FU.get(this);
        while (true) {
            int i = C8434Wja3o2vx62.Wja3o2vx62;
            R7N8DF4OVS = wja3o2vx62.R7N8DF4OVS(obj, obj2, (C8428OooO00o) null);
            if (R7N8DF4OVS == C8425BsUTWEAMAI.REHASH) {
                wja3o2vx62 = wja3o2vx62.cWbN6pumKk();
                core$volatile$FU.set(this, wja3o2vx62);
            }
        }
        return R7N8DF4OVS;
    }

    public final void OooO0OO() {
        if (this.weakRefQueue != null) {
            while (true) {
                try {
                    Reference<? extends Object> remove = this.weakRefQueue.remove();
                    C8255OooO0o0.OooOO0O(remove, "null cannot be cast to non-null type kotlinx.coroutines.debug.internal.HashedWeakRef<*>");
                    ((C8434Wja3o2vx62) core$volatile$FU.get(this)).DxDJysLV5r((C8428OooO00o) remove);
                } catch (InterruptedException unused) {
                    Thread.currentThread().interrupt();
                    return;
                }
            }
        } else {
            throw new IllegalStateException("Must be created with weakRefQueue = true".toString());
        }
    }

    public final void clear() {
        Iterator it2 = ((C8426DxDJysLV5r) DxDJysLV5r()).iterator();
        while (it2.hasNext()) {
            remove(it2.next());
        }
    }

    public final Object get(Object obj) {
        if (obj == null) {
            return null;
        }
        return ((C8434Wja3o2vx62) core$volatile$FU.get(this)).BsUTWEAMAI(obj);
    }

    public final Object put(Object obj, Object obj2) {
        int i = C8434Wja3o2vx62.Wja3o2vx62;
        Object R7N8DF4OVS = ((C8434Wja3o2vx62) core$volatile$FU.get(this)).R7N8DF4OVS(obj, obj2, (C8428OooO00o) null);
        if (R7N8DF4OVS == C8425BsUTWEAMAI.REHASH) {
            R7N8DF4OVS = OooO0O0(obj, obj2);
        }
        if (R7N8DF4OVS == null) {
            _size$volatile$FU.incrementAndGet(this);
        }
        return R7N8DF4OVS;
    }

    public final Object remove(Object obj) {
        if (obj == null) {
            return null;
        }
        int i = C8434Wja3o2vx62.Wja3o2vx62;
        Object R7N8DF4OVS = ((C8434Wja3o2vx62) core$volatile$FU.get(this)).R7N8DF4OVS(obj, (Object) null, (C8428OooO00o) null);
        if (R7N8DF4OVS == C8425BsUTWEAMAI.REHASH) {
            R7N8DF4OVS = OooO0O0(obj, (Object) null);
        }
        if (R7N8DF4OVS != null) {
            _size$volatile$FU.decrementAndGet(this);
        }
        return R7N8DF4OVS;
    }
}
