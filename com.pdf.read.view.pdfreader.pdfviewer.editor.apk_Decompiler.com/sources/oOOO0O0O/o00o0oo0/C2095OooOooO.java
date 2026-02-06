package oOOO0O0O.o00O0OO0;

import android.os.Handler;
import com.facebook.bolts.SJowARcXwM;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00o0.C1994OoooOOo;

/* renamed from: oOOO0O0O.o00O0OO0.OooOooO  reason: case insensitive filesystem */
public final class C2095OooOooO {
    public final int HISPj7KHQ7;
    public final C2091OooOoO0 Wja3o2vx62;
    private final CopyOnWriteArrayList<C2093OooOoo> listenerAndHandlers;

    public C2095OooOooO(CopyOnWriteArrayList copyOnWriteArrayList, int i, C2091OooOoO0 oooOoO0) {
        this.listenerAndHandlers = copyOnWriteArrayList;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOoO0;
    }

    public final void BsUTWEAMAI(OooOOOO oooOOOO, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C1994OoooOOo(this, next.Wja3o2vx62, oooOOOO, oooOo0, iOException, z, 1));
        }
    }

    public final void DxDJysLV5r(OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C2094OooOoo0(this, next.Wja3o2vx62, oooOOOO, oooOo0, 1));
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o00O0OO0.OooOoo, java.lang.Object] */
    public final void HISPj7KHQ7(Handler handler, C2096OooOooo oooOooo) {
        handler.getClass();
        CopyOnWriteArrayList<C2093OooOoo> copyOnWriteArrayList = this.listenerAndHandlers;
        ? obj = new Object();
        obj.HISPj7KHQ7 = handler;
        obj.Wja3o2vx62 = oooOooo;
        copyOnWriteArrayList.add(obj);
    }

    public final void R7N8DF4OVS(OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C2094OooOoo0(this, next.Wja3o2vx62, oooOOOO, oooOo0, 0));
        }
    }

    public final C2095OooOooO SJowARcXwM(int i, C2091OooOoO0 oooOoO0) {
        return new C2095OooOooO(this.listenerAndHandlers, i, oooOoO0);
    }

    public final void Wja3o2vx62(C2087OooOo0 oooOo0) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new SJowARcXwM(this, 12, next.Wja3o2vx62, oooOo0));
        }
    }

    public final void cWbN6pumKk(C2096OooOooo oooOooo) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            if (next.Wja3o2vx62 == oooOooo) {
                this.listenerAndHandlers.remove(next);
            }
        }
    }

    public final void eyd3OXAZgV(OooOOOO oooOOOO, C2087OooOo0 oooOo0) {
        Iterator<C2093OooOoo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            C2093OooOoo next = it2.next();
            C1919OooOo0o.OooOoO0(next.HISPj7KHQ7, new C2094OooOoo0(this, next.Wja3o2vx62, oooOOOO, oooOo0, 2));
        }
    }
}
