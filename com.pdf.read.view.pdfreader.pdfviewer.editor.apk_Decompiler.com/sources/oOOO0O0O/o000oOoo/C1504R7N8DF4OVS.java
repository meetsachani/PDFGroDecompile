package oOOO0O0O.o000OooO;

import com.ironsource.m5;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000OooO.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C1504R7N8DF4OVS extends C1501BsUTWEAMAI {
    private final Object lock = new Object();

    public C1504R7N8DF4OVS(int i) {
        super(i);
    }

    public final boolean HISPj7KHQ7(Object obj) {
        boolean HISPj7KHQ7;
        C8255OooO0o0.OooOOO0(obj, m5.p);
        synchronized (this.lock) {
            HISPj7KHQ7 = super.HISPj7KHQ7(obj);
        }
        return HISPj7KHQ7;
    }

    public final Object Wja3o2vx62() {
        Object Wja3o2vx62;
        synchronized (this.lock) {
            Wja3o2vx62 = super.Wja3o2vx62();
        }
        return Wja3o2vx62;
    }
}
