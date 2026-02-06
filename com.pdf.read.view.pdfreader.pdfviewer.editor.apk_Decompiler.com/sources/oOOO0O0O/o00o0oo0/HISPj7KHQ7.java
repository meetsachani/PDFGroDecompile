package oOOO0O0O.o00O0OO0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.o00O00o.C1953OooOOOo;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;
import oOOO0O0O.oo00o.C3523OooO0oo;
import oOOO0O0O.oo00o.OooO;

public abstract class HISPj7KHQ7 implements C2092OooOoOO {
    private final C3523OooO0oo drmEventDispatcher = new C3523OooO0oo(new CopyOnWriteArrayList(), 0, (C2091OooOoO0) null);
    private final HashSet<C2090OooOoO> enabledMediaSourceCallers = new HashSet<>(1);
    private final C2095OooOooO eventDispatcher = new C2095OooOooO(new CopyOnWriteArrayList(), 0, (C2091OooOoO0) null);
    private Looper looper;
    private final ArrayList<C2090OooOoO> mediaSourceCallers = new ArrayList<>(1);
    private C1953OooOOOo playerId;
    private C1898OoooOO0 timeline;

    public final boolean OooO() {
        return !this.enabledMediaSourceCallers.isEmpty();
    }

    public final C3523OooO0oo OooO00o(C2091OooOoO0 oooOoO0) {
        return this.drmEventDispatcher.OyIbF7L6XB(0, oooOoO0);
    }

    public final C2095OooOooO OooO0O0(int i, C2091OooOoO0 oooOoO0) {
        return this.eventDispatcher.SJowARcXwM(i, oooOoO0);
    }

    public final C2095OooOooO OooO0OO(C2091OooOoO0 oooOoO0) {
        return this.eventDispatcher.SJowARcXwM(0, oooOoO0);
    }

    public final void OooO0Oo(C2090OooOoO oooOoO) {
        boolean z = !this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.remove(oooOoO);
        if (z && this.enabledMediaSourceCallers.isEmpty()) {
            OooO0o0();
        }
    }

    public final void OooO0o(C2090OooOoO oooOoO) {
        this.looper.getClass();
        boolean isEmpty = this.enabledMediaSourceCallers.isEmpty();
        this.enabledMediaSourceCallers.add(oooOoO);
        if (isEmpty) {
            OooO0oO();
        }
    }

    public void OooO0o0() {
    }

    public void OooO0oO() {
    }

    public final C1953OooOOOo OooO0oo() {
        C1953OooOOOo oooOOOo = this.playerId;
        C8253OooO0Oo.OooOOOO(oooOOOo);
        return oooOOOo;
    }

    public final void OooOO0(C2090OooOoO oooOoO, OooOOO0 oooOOO0, C1953OooOOOo oooOOOo) {
        Looper myLooper = Looper.myLooper();
        Looper looper2 = this.looper;
        C8253OooO0Oo.OooO0oo(looper2 == null || looper2 == myLooper);
        this.playerId = oooOOOo;
        C1898OoooOO0 ooooOO0 = this.timeline;
        this.mediaSourceCallers.add(oooOoO);
        if (this.looper == null) {
            this.looper = myLooper;
            this.enabledMediaSourceCallers.add(oooOoO);
            OooOO0O(oooOOO0);
        } else if (ooooOO0 != null) {
            OooO0o(oooOoO);
            oooOoO.HISPj7KHQ7(this, ooooOO0);
        }
    }

    public abstract void OooOO0O(OooOOO0 oooOOO0);

    public final void OooOO0o(C1898OoooOO0 ooooOO0) {
        this.timeline = ooooOO0;
        Iterator<C2090OooOoO> it2 = this.mediaSourceCallers.iterator();
        while (it2.hasNext()) {
            it2.next().HISPj7KHQ7(this, ooooOO0);
        }
    }

    public abstract void OooOOO();

    public final void OooOOO0(C2090OooOoO oooOoO) {
        this.mediaSourceCallers.remove(oooOoO);
        if (this.mediaSourceCallers.isEmpty()) {
            this.looper = null;
            this.timeline = null;
            this.playerId = null;
            this.enabledMediaSourceCallers.clear();
            OooOOO();
            return;
        }
        OooO0Oo(oooOoO);
    }

    public final void OooOOOO(OooO oooO) {
        this.drmEventDispatcher.SJowARcXwM(oooO);
    }

    public final void OooOOOo(C2096OooOooo oooOooo) {
        this.eventDispatcher.cWbN6pumKk(oooOooo);
    }

    public final C3523OooO0oo OyIbF7L6XB(int i, C2091OooOoO0 oooOoO0) {
        return this.drmEventDispatcher.OyIbF7L6XB(i, oooOoO0);
    }

    public final void SJowARcXwM(Handler handler, C2096OooOooo oooOooo) {
        handler.getClass();
        this.eventDispatcher.HISPj7KHQ7(handler, oooOooo);
    }

    public final void cWbN6pumKk(Handler handler, OooO oooO) {
        handler.getClass();
        this.drmEventDispatcher.HISPj7KHQ7(handler, oooO);
    }
}
