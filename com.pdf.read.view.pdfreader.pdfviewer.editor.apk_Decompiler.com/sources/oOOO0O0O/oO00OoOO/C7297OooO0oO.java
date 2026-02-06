package oOOO0O0O.oO00OOOo;

import com.ping.comed.cache.R7N8DF4OVS;
import com.ping.comed.cache.Wja3o2vx62;
import com.ping.comed.util.concurrent.HISPj7KHQ7;
import java.lang.ref.ReferenceQueue;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0ooOO.C3471R7N8DF4OVS;
import oOOO0O0O.oO00OOO.OooOOO;
import oOOO0O0O.oO00OOoo.C7320BsUTWEAMAI;
import oOOO0O0O.oO00OOoo.C7321DxDJysLV5r;
import oOOO0O0O.oO00OOoo.C7323OooO00o;
import oOOO0O0O.oO00OOoo.C7325OooO0OO;
import oOOO0O0O.oO00OOoo.C7327OooO0o;
import oOOO0O0O.oO00OOoo.C7329OyIbF7L6XB;
import oOOO0O0O.oO00OOoo.C7330R7N8DF4OVS;
import oOOO0O0O.oO00OOoo.C7331SJowARcXwM;

/* renamed from: oOOO0O0O.oO00OOOo.OooO0oO  reason: case insensitive filesystem */
public final class C7297OooO0oO implements OooOOOO {
    public volatile OooOOOO o0000OO;
    public final C7327OooO0o o0000OO0;
    public final OooOOO o0000OOO;

    public C7297OooO0oO() {
        this(R7N8DF4OVS.o000Oo0);
    }

    public final OooOOOO BsUTWEAMAI(ReferenceQueue referenceQueue, Object obj, OooO oooO) {
        return this;
    }

    public final int DxDJysLV5r() {
        return this.o0000OO.DxDJysLV5r();
    }

    public final OooO HISPj7KHQ7() {
        return null;
    }

    public final C7323OooO00o R7N8DF4OVS(Object obj, Wja3o2vx62 wja3o2vx62) {
        this.o0000OOO.Wja3o2vx62();
        Object obj2 = this.o0000OO.get();
        if (obj2 == null) {
            try {
                Object load = wja3o2vx62.load(obj);
                if (this.o0000OO0.Wja3o2vx62(load)) {
                    return this.o0000OO0;
                }
                int i = C7329OyIbF7L6XB.HISPj7KHQ7;
                return new C7331SJowARcXwM(load);
            } catch (Throwable th) {
                if (th instanceof InterruptedException) {
                    Thread.currentThread().interrupt();
                }
                if (this.o0000OO0.eyd3OXAZgV(th)) {
                    return this.o0000OO0;
                }
                int i2 = C7329OyIbF7L6XB.HISPj7KHQ7;
                return new C7330R7N8DF4OVS(th);
            }
        } else {
            C7323OooO00o reload = wja3o2vx62.reload(obj, obj2);
            if (reload == null) {
                int i3 = C7329OyIbF7L6XB.HISPj7KHQ7;
                return new C7331SJowARcXwM((Object) null);
            }
            C3471R7N8DF4OVS r7n8df4ovs = new C3471R7N8DF4OVS(this, 8);
            int i4 = C7329OyIbF7L6XB.HISPj7KHQ7;
            C7325OooO0OO oooO0OO = new C7325OooO0OO();
            C7320BsUTWEAMAI bsUTWEAMAI = new C7320BsUTWEAMAI(new C7321DxDJysLV5r(r7n8df4ovs), reload);
            reload.HISPj7KHQ7(bsUTWEAMAI, oooO0OO);
            return bsUTWEAMAI;
        }
    }

    public final Object Wja3o2vx62() {
        return DxDJysLV5r.OooOOO0(this.o0000OO0);
    }

    public final void eyd3OXAZgV(Object obj) {
        if (obj != null) {
            this.o0000OO0.Wja3o2vx62(obj);
        } else {
            this.o0000OO = R7N8DF4OVS.o000Oo0;
        }
    }

    public final Object get() {
        return this.o0000OO.get();
    }

    public final boolean isActive() {
        return this.o0000OO.isActive();
    }

    public final boolean isLoading() {
        return true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO00OOoo.OooO0o, com.ping.comed.util.concurrent.HISPj7KHQ7] */
    public C7297OooO0oO(OooOOOO oooOOOO) {
        this.o0000OO0 = new HISPj7KHQ7();
        this.o0000OOO = new OooOOO();
        this.o0000OO = oooOOOO;
    }
}
