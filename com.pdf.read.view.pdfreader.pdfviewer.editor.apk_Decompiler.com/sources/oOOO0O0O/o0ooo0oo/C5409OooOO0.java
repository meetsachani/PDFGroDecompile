package oOOO0O0O.o0Ooo0oo;

import com.google.common.cache.R7N8DF4OVS;
import com.google.common.cache.Wja3o2vx62;
import com.google.common.util.concurrent.cWbN6pumKk;
import java.lang.ref.ReferenceQueue;
import oOOO0O0O.o00OO0O.C2245OooO0Oo;
import oOOO0O0O.o0Ooo0oO.C5386OooOo0o;
import oOOO0O0O.o0Ooooo0.C5537OooOoOO;
import oOOO0O0O.o0Ooooo0.C5541OooOooo;
import oOOO0O0O.o0Ooooo0.OooOo;

/* renamed from: oOOO0O0O.o0Ooo0oo.OooOO0  reason: case insensitive filesystem */
public final class C5409OooOO0 implements C5417OooOOo0 {
    public final C5541OooOooo o0000OO;
    public volatile C5417OooOOo0 o0000OO0;
    public final C5386OooOo0o o0000OOO;
    public final Thread o0000OOo;

    public C5409OooOO0() {
        this(R7N8DF4OVS.o000Oo0);
    }

    public final C5417OooOOo0 BsUTWEAMAI(ReferenceQueue referenceQueue, Object obj, C5426OooOoOO oooOoOO) {
        return this;
    }

    public final int DxDJysLV5r() {
        return this.o0000OO0.DxDJysLV5r();
    }

    public final C5426OooOoOO HISPj7KHQ7() {
        return null;
    }

    /* JADX WARNING: type inference failed for: r3v4, types: [java.lang.Object, com.google.common.util.concurrent.Wja3o2vx62] */
    public final C5537OooOoOO R7N8DF4OVS(Object obj, Wja3o2vx62 wja3o2vx62) {
        C5541OooOooo oooOooo;
        try {
            this.o0000OOO.eyd3OXAZgV();
            Object obj2 = this.o0000OO0.get();
            if (obj2 == null) {
                Object load = wja3o2vx62.load(obj);
                return this.o0000OO.OooOOO0(load) ? this.o0000OO : load == null ? OooOo.o0000OO0 : new OooOo(load);
            }
            C5537OooOoOO reload = wja3o2vx62.reload(obj, obj2);
            return reload == null ? OooOo.o0000OO0 : cWbN6pumKk.Wja3o2vx62(reload, new C2245OooO0Oo(this, 3), cWbN6pumKk.HISPj7KHQ7());
        } catch (Throwable th) {
            if (this.o0000OO.OooOOO(th)) {
                oooOooo = this.o0000OO;
            } else {
                ? obj3 = new Object();
                obj3.OooOOO(th);
                oooOooo = obj3;
            }
            if (th instanceof InterruptedException) {
                Thread.currentThread().interrupt();
            }
            return oooOooo;
        }
    }

    public final Object Wja3o2vx62() {
        return oOOO0O0O.oOOO0OO0.Wja3o2vx62.Oooo000(this.o0000OO);
    }

    public final void eyd3OXAZgV(Object obj) {
        if (obj != null) {
            this.o0000OO.OooOOO0(obj);
        } else {
            this.o0000OO0 = R7N8DF4OVS.o000Oo0;
        }
    }

    public final Object get() {
        return this.o0000OO0.get();
    }

    public final boolean isActive() {
        return this.o0000OO0.isActive();
    }

    public final boolean isLoading() {
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.o0Ooooo0.OooOooo, java.lang.Object] */
    public C5409OooOO0(C5417OooOOo0 oooOOo0) {
        this.o0000OO = new Object();
        this.o0000OOO = new C5386OooOo0o();
        this.o0000OO0 = oooOOo0;
        this.o0000OOo = Thread.currentThread();
    }
}
