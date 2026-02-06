package oOOO0O0O.ooOOO0Oo;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import org.jetbrains.annotations.NotNull;

public class eyd3OXAZgV {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _removedRef$FU;
    @NotNull
    volatile /* synthetic */ Object _next = this;
    @NotNull
    volatile /* synthetic */ Object _prev = this;
    @NotNull
    private volatile /* synthetic */ Object _removedRef = null;

    static {
        Class<eyd3OXAZgV> cls = eyd3OXAZgV.class;
        Class<Object> cls2 = Object.class;
        AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_next");
        AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_prev");
        _removedRef$FU = AtomicReferenceFieldUpdater.newUpdater(cls, cls2, "_removedRef");
    }

    public final Object HISPj7KHQ7() {
        return this._next;
    }

    public final eyd3OXAZgV Wja3o2vx62() {
        Object obj = this._next;
        int i = C9947Wja3o2vx62.HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(obj, "<this>");
        return (eyd3OXAZgV) obj;
    }

    public final String toString() {
        return C8256OooO0oO.Wja3o2vx62(getClass()).getSimpleName() + '@' + hashCode();
    }
}
