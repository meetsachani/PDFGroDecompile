package oOOO0O0O.o0OOo0o;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.Oooo000.C0588OooO0o0;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0Oo0.OooOo00;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0OOo0o.OooO0o  reason: case insensitive filesystem */
public final class C4277OooO0o {
    public final int HISPj7KHQ7;
    public final OooOo00 Wja3o2vx62;
    private final CopyOnWriteArrayList<C4278OooO0o0> listenerAndHandlers;

    public C4277OooO0o() {
        this(new CopyOnWriteArrayList(), 0, (OooOo00) null);
    }

    public final void BsUTWEAMAI(int i) {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C0588OooO0o0((Object) this, (Object) next.Wja3o2vx62, i, 9));
        }
    }

    public final void DxDJysLV5r() {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4276OooO0Oo(this, next.Wja3o2vx62, 2));
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.lang.Object, oOOO0O0O.o0OOo0o.OooO0o0] */
    public final void HISPj7KHQ7(Handler handler, C4279OooO0oO oooO0oO) {
        handler.getClass();
        oooO0oO.getClass();
        CopyOnWriteArrayList<C4278OooO0o0> copyOnWriteArrayList = this.listenerAndHandlers;
        ? obj = new Object();
        obj.HISPj7KHQ7 = handler;
        obj.Wja3o2vx62 = oooO0oO;
        copyOnWriteArrayList.add(obj);
    }

    public final C4277OooO0o OyIbF7L6XB(int i, OooOo00 oooOo00) {
        return new C4277OooO0o(this.listenerAndHandlers, i, oooOo00);
    }

    public final void R7N8DF4OVS(Exception exc) {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C3429HISPj7KHQ7(this, 12, next.Wja3o2vx62, exc));
        }
    }

    public final void SJowARcXwM(C4279OooO0oO oooO0oO) {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            if (next.Wja3o2vx62 == oooO0oO) {
                this.listenerAndHandlers.remove(next);
            }
        }
    }

    public final void Wja3o2vx62() {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4276OooO0Oo(this, next.Wja3o2vx62, 3));
        }
    }

    public final void cWbN6pumKk() {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4276OooO0Oo(this, next.Wja3o2vx62, 0));
        }
    }

    public final void eyd3OXAZgV() {
        Iterator<C4278OooO0o0> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C4278OooO0o0 next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4276OooO0Oo(this, next.Wja3o2vx62, 1));
        }
    }

    public C4277OooO0o(CopyOnWriteArrayList copyOnWriteArrayList, int i, OooOo00 oooOo00) {
        this.listenerAndHandlers = copyOnWriteArrayList;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOo00;
    }
}
