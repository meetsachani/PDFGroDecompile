package oOOO0O0O.o00o0oOO;

import java.util.HashMap;
import oOOO0O0O.o00o0Oo.C2818eyd3OXAZgV;
import oOOO0O0O.o00o0Oo0.C2830OooO0oo;
import oOOO0O0O.o00o0Oo0.C2837OooOOOo;
import oOOO0O0O.o00o0oO.C2904OyIbF7L6XB;

/* renamed from: oOOO0O0O.o00o0oOO.OooOOo0  reason: case insensitive filesystem */
public final class C2934OooOOo0 {
    private static final String TAG = C2830OooO0oo.OyIbF7L6XB("WorkTimer");
    public final Object DxDJysLV5r = new Object();
    public final C2837OooOOOo HISPj7KHQ7;
    public final HashMap Wja3o2vx62 = new HashMap();
    public final HashMap eyd3OXAZgV = new HashMap();

    public C2934OooOOo0(C2818eyd3OXAZgV eyd3oxazgv) {
        this.HISPj7KHQ7 = eyd3oxazgv;
    }

    public final void HISPj7KHQ7(C2904OyIbF7L6XB oyIbF7L6XB, C2932OooOOOO oooOOOO) {
        synchronized (this.DxDJysLV5r) {
            C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
            String str = TAG;
            BsUTWEAMAI.HISPj7KHQ7(str, "Starting timer for " + oyIbF7L6XB);
            Wja3o2vx62(oyIbF7L6XB);
            C2933OooOOOo oooOOOo = new C2933OooOOOo(this, oyIbF7L6XB);
            this.Wja3o2vx62.put(oyIbF7L6XB, oooOOOo);
            this.eyd3OXAZgV.put(oyIbF7L6XB, oooOOOO);
            ((C2818eyd3OXAZgV) this.HISPj7KHQ7).Wja3o2vx62(oooOOOo, 600000);
        }
    }

    public final void Wja3o2vx62(C2904OyIbF7L6XB oyIbF7L6XB) {
        synchronized (this.DxDJysLV5r) {
            try {
                if (((C2933OooOOOo) this.Wja3o2vx62.remove(oyIbF7L6XB)) != null) {
                    C2830OooO0oo BsUTWEAMAI = C2830OooO0oo.BsUTWEAMAI();
                    String str = TAG;
                    BsUTWEAMAI.HISPj7KHQ7(str, "Stopping timer for " + oyIbF7L6XB);
                    this.eyd3OXAZgV.remove(oyIbF7L6XB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
