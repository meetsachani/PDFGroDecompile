package oOOO0O0O.oO0oOoO0;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoO0.OooooOo  reason: case insensitive filesystem */
public final class C8401OooooOo implements C8391OoooOO0 {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _exceptionsHolder$volatile$FU;
    private static final /* synthetic */ AtomicIntegerFieldUpdater _isCompleting$volatile$FU;
    private static final /* synthetic */ AtomicReferenceFieldUpdater _rootCause$volatile$FU;
    private volatile /* synthetic */ Object _exceptionsHolder$volatile;
    private volatile /* synthetic */ int _isCompleting$volatile = 0;
    private volatile /* synthetic */ Object _rootCause$volatile;
    @NotNull
    private final o00Oo0 list;

    static {
        Class<C8401OooooOo> cls = C8401OooooOo.class;
        _isCompleting$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(cls, "_isCompleting$volatile");
        Class<Object> cls2 = Object.class;
        _rootCause$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_rootCause$volatile");
        _exceptionsHolder$volatile$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_exceptionsHolder$volatile");
    }

    public C8401OooooOo(o00Oo0 o00oo0, Throwable th) {
        this.list = o00oo0;
        this._rootCause$volatile = th;
    }

    public final boolean BsUTWEAMAI() {
        return _isCompleting$volatile$FU.get(this) != 0;
    }

    public final boolean DxDJysLV5r() {
        return eyd3OXAZgV() != null;
    }

    public final void HISPj7KHQ7(Throwable th) {
        Throwable eyd3OXAZgV = eyd3OXAZgV();
        if (eyd3OXAZgV == null) {
            _rootCause$volatile$FU.set(this, th);
        } else if (th != eyd3OXAZgV) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _exceptionsHolder$volatile$FU;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj == null) {
                atomicReferenceFieldUpdater.set(this, th);
            } else if (obj instanceof Throwable) {
                if (th != obj) {
                    ArrayList arrayList = new ArrayList(4);
                    arrayList.add(obj);
                    arrayList.add(th);
                    atomicReferenceFieldUpdater.set(this, arrayList);
                }
            } else if (obj instanceof ArrayList) {
                ((ArrayList) obj).add(th);
            } else {
                throw new IllegalStateException(("State is " + obj).toString());
            }
        }
    }

    public final boolean R7N8DF4OVS() {
        return _exceptionsHolder$volatile$FU.get(this) == C8405Ooooooo.SEALED;
    }

    public final void SJowARcXwM() {
        _isCompleting$volatile$FU.set(this, 1);
    }

    public final o00Oo0 Wja3o2vx62() {
        return this.list;
    }

    public final ArrayList cWbN6pumKk(Throwable th) {
        ArrayList arrayList;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _exceptionsHolder$volatile$FU;
        Object obj = atomicReferenceFieldUpdater.get(this);
        if (obj == null) {
            arrayList = new ArrayList(4);
        } else if (obj instanceof Throwable) {
            ArrayList arrayList2 = new ArrayList(4);
            arrayList2.add(obj);
            arrayList = arrayList2;
        } else if (obj instanceof ArrayList) {
            arrayList = (ArrayList) obj;
        } else {
            throw new IllegalStateException(("State is " + obj).toString());
        }
        Throwable eyd3OXAZgV = eyd3OXAZgV();
        if (eyd3OXAZgV != null) {
            arrayList.add(0, eyd3OXAZgV);
        }
        if (th != null && !th.equals(eyd3OXAZgV)) {
            arrayList.add(th);
        }
        atomicReferenceFieldUpdater.set(this, C8405Ooooooo.SEALED);
        return arrayList;
    }

    public final Throwable eyd3OXAZgV() {
        return (Throwable) _rootCause$volatile$FU.get(this);
    }

    public final boolean isActive() {
        return eyd3OXAZgV() == null;
    }

    public final String toString() {
        return "Finishing[cancelling=" + DxDJysLV5r() + ", completing=" + BsUTWEAMAI() + ", rootCause=" + eyd3OXAZgV() + ", exceptions=" + _exceptionsHolder$volatile$FU.get(this) + ", list=" + this.list + ']';
    }
}
