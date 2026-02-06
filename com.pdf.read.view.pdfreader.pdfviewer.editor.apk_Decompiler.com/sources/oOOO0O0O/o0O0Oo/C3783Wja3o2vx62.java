package oOOO0O0O.o0O0OO;

import android.util.Log;
import oOOO0O0O.o000OooO.C1502DxDJysLV5r;
import oOOO0O0O.o000OooO.C1504R7N8DF4OVS;

/* renamed from: oOOO0O0O.o0O0OO.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3783Wja3o2vx62 implements C1502DxDJysLV5r {
    private final C3781HISPj7KHQ7 factory;
    private final C1502DxDJysLV5r pool;
    private final C3780DxDJysLV5r resetter;

    public C3783Wja3o2vx62(C1504R7N8DF4OVS r7n8df4ovs, C3781HISPj7KHQ7 hISPj7KHQ7, C3780DxDJysLV5r dxDJysLV5r) {
        this.pool = r7n8df4ovs;
        this.factory = hISPj7KHQ7;
        this.resetter = dxDJysLV5r;
    }

    public final boolean HISPj7KHQ7(Object obj) {
        if (obj instanceof C3785eyd3OXAZgV) {
            ((C3785eyd3OXAZgV) obj).Wja3o2vx62().HISPj7KHQ7(true);
        }
        this.resetter.OooO0O0(obj);
        return this.pool.HISPj7KHQ7(obj);
    }

    public final Object Wja3o2vx62() {
        Object Wja3o2vx62 = this.pool.Wja3o2vx62();
        if (Wja3o2vx62 == null) {
            Wja3o2vx62 = this.factory.Wja3o2vx62();
            if (Log.isLoggable("FactoryPools", 2)) {
                Log.v("FactoryPools", "Created new " + Wja3o2vx62.getClass());
            }
        }
        if (Wja3o2vx62 instanceof C3785eyd3OXAZgV) {
            ((C3785eyd3OXAZgV) Wja3o2vx62).Wja3o2vx62().HISPj7KHQ7(false);
        }
        return Wja3o2vx62;
    }
}
