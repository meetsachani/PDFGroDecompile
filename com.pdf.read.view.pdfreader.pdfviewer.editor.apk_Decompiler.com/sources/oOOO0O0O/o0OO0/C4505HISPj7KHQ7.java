package oOOO0O0O.o0Oo0;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0OOo0OO.C4223OooO0oo;
import oOOO0O0O.o0OOo0o.C4277OooO0o;
import oOOO0O0O.o0OOo0o.C4279OooO0oO;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;

/* renamed from: oOOO0O0O.o0Oo0.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C4505HISPj7KHQ7 implements C4516OooOo0O {
    private final C4277OooO0o drmEventDispatcher = new C4277OooO0o();
    private final HashSet<C4515OooOo0> enabledMediaSourceCallers = new HashSet<>(1);
    private final C4519OooOoO0 eventDispatcher = new C4519OooOoO0();
    @Nullable
    private Looper looper;
    private final ArrayList<C4515OooOo0> mediaSourceCallers = new ArrayList<>(1);
    @Nullable
    private C4223OooO0oo playerId;
    @Nullable
    private C4204o00000oO timeline;

    public final void OooO(C4515OooOo0 oooOo0, C4676Oooo00o oooo00o, C4223OooO0oo oooO0oo) {
        Looper myLooper = Looper.myLooper();
        Looper looper2 = this.looper;
        C3607eyd3OXAZgV.OooO00o(looper2 == null || looper2 == myLooper);
        this.playerId = oooO0oo;
        C4204o00000oO o00000oo = this.timeline;
        this.mediaSourceCallers.add(oooOo0);
        if (this.looper == null) {
            this.looper = myLooper;
            this.enabledMediaSourceCallers.add(oooOo0);
            OooOO0(oooo00o);
        } else if (o00000oo != null) {
            OooO0o0(oooOo0);
            oooOo0.HISPj7KHQ7(this, o00000oo);
        }
    }

    public final C4519OooOoO0 OooO00o(int i, OooOo00 oooOo00) {
        return this.eventDispatcher.OyIbF7L6XB(i, oooOo00);
    }

    public final C4519OooOoO0 OooO0O0(OooOo00 oooOo00) {
        return this.eventDispatcher.OyIbF7L6XB(0, oooOo00);
    }

    public final void OooO0OO(C4515OooOo0 oooOo0) {
        boolean z = !this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.remove(oooOo0);
        if (z && this.enabledMediaSourceCallers.isEmpty()) {
            OooO0Oo();
        }
    }

    public void OooO0Oo() {
    }

    public void OooO0o() {
    }

    public final void OooO0o0(C4515OooOo0 oooOo0) {
        this.looper.getClass();
        boolean isEmpty = this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.add(oooOo0);
        if (isEmpty) {
            OooO0o();
        }
    }

    public final C4223OooO0oo OooO0oO() {
        C4223OooO0oo oooO0oo = this.playerId;
        C3607eyd3OXAZgV.OooO0o0(oooO0oo);
        return oooO0oo;
    }

    public final boolean OooO0oo() {
        return !this.enabledMediaSourceCallers.isEmpty();
    }

    public abstract void OooOO0(C4676Oooo00o oooo00o);

    public final void OooOO0O(C4204o00000oO o00000oo) {
        this.timeline = o00000oo;
        Iterator<C4515OooOo0> it2 = this.mediaSourceCallers.iterator();
        while (it2.hasNext()) {
            it2.next().HISPj7KHQ7(this, o00000oo);
        }
    }

    public final void OooOO0o(C4515OooOo0 oooOo0) {
        this.mediaSourceCallers.remove(oooOo0);
        if (this.mediaSourceCallers.isEmpty()) {
            this.looper = null;
            this.timeline = null;
            this.playerId = null;
            this.enabledMediaSourceCallers.clear();
            OooOOO0();
            return;
        }
        OooO0OO(oooOo0);
    }

    public final void OooOOO(C4279OooO0oO oooO0oO) {
        this.drmEventDispatcher.SJowARcXwM(oooO0oO);
    }

    public abstract void OooOOO0();

    public final void OooOOOO(C4518OooOoO oooOoO) {
        this.eventDispatcher.SJowARcXwM(oooOoO);
    }

    public final C4277OooO0o OyIbF7L6XB(OooOo00 oooOo00) {
        return this.drmEventDispatcher.OyIbF7L6XB(0, oooOo00);
    }

    public final void R7N8DF4OVS(Handler handler, C4279OooO0oO oooO0oO) {
        handler.getClass();
        this.drmEventDispatcher.HISPj7KHQ7(handler, oooO0oO);
    }

    public final C4277OooO0o SJowARcXwM(int i, OooOo00 oooOo00) {
        return this.drmEventDispatcher.OyIbF7L6XB(i, oooOo00);
    }

    public final void cWbN6pumKk(Handler handler, C4518OooOoO oooOoO) {
        handler.getClass();
        this.eventDispatcher.HISPj7KHQ7(handler, oooOoO);
    }
}
