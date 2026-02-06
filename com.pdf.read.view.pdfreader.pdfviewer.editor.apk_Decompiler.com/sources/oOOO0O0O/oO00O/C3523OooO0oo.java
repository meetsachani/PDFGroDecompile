package oOOO0O0O.oo00o;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O0OO0.C2091OooOoO0;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;

/* renamed from: oOOO0O0O.oo00o.OooO0oo  reason: case insensitive filesystem */
public final class C3523OooO0oo {
    public final int HISPj7KHQ7;
    public final C2091OooOoO0 Wja3o2vx62;
    private final CopyOnWriteArrayList<C3522OooO0oO> listenerAndHandlers;

    public C3523OooO0oo(CopyOnWriteArrayList copyOnWriteArrayList, int i, C2091OooOoO0 oooOoO0) {
        this.listenerAndHandlers = copyOnWriteArrayList;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOoO0;
    }

    public final void BsUTWEAMAI(int i) {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C0588OooO0o0((Object) this, (Object) next.Wja3o2vx62, i, 15));
        }
    }

    public final void DxDJysLV5r() {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new OooO0o(this, next.Wja3o2vx62, 2));
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.oo00o.OooO0oO] */
    public final void HISPj7KHQ7(Handler handler, OooO oooO) {
        handler.getClass();
        CopyOnWriteArrayList<C3522OooO0oO> copyOnWriteArrayList = this.listenerAndHandlers;
        ? obj = new Object();
        obj.HISPj7KHQ7 = handler;
        obj.Wja3o2vx62 = oooO;
        copyOnWriteArrayList.add(obj);
    }

    public final C3523OooO0oo OyIbF7L6XB(int i, C2091OooOoO0 oooOoO0) {
        return new C3523OooO0oo(this.listenerAndHandlers, i, oooOoO0);
    }

    public final void R7N8DF4OVS(Exception exc) {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C6610SJowARcXwM(this, 17, next.Wja3o2vx62, exc));
        }
    }

    public final void SJowARcXwM(OooO oooO) {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            if (next.Wja3o2vx62 == oooO) {
                this.listenerAndHandlers.remove(next);
            }
        }
    }

    public final void Wja3o2vx62() {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new OooO0o(this, next.Wja3o2vx62, 3));
        }
    }

    public final void cWbN6pumKk() {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new OooO0o(this, next.Wja3o2vx62, 0));
        }
    }

    public final void eyd3OXAZgV() {
        Iterator<C3522OooO0oO> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C3522OooO0oO next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new OooO0o(this, next.Wja3o2vx62, 1));
        }
    }
}
