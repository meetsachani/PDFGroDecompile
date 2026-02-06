package oOOO0O0O.o0OOO0O0;

import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.ArrayList;
import oOOO0O0O.OooOOoo.OooO00o;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0ooo.C4007BsUTWEAMAI;
import oOOO0O0O.o0OO0ooo.C4008DxDJysLV5r;
import oOOO0O0O.o0OOOO.C4019HISPj7KHQ7;

public final class BsUTWEAMAI {
    public final DxDJysLV5r BsUTWEAMAI;
    public final C3711cWbN6pumKk DxDJysLV5r;
    public final C3979cWbN6pumKk HISPj7KHQ7;
    public boolean OooO00o = false;
    public boolean OooO0O0 = false;
    public boolean OooO0OO = false;
    public int OyIbF7L6XB = 0;
    public final Object R7N8DF4OVS = new Object();
    public C4019HISPj7KHQ7 SJowARcXwM = null;
    public final C4007BsUTWEAMAI Wja3o2vx62;
    public Wja3o2vx62 cWbN6pumKk = null;
    public final ArrayList eyd3OXAZgV;

    public BsUTWEAMAI(C3979cWbN6pumKk cwbn6pumkk, C4007BsUTWEAMAI bsUTWEAMAI, R7N8DF4OVS r7n8df4ovs, C3711cWbN6pumKk cwbn6pumkk2, DxDJysLV5r dxDJysLV5r) {
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.Wja3o2vx62 = bsUTWEAMAI;
        ArrayList arrayList = new ArrayList();
        this.eyd3OXAZgV = arrayList;
        arrayList.add(r7n8df4ovs);
        this.DxDJysLV5r = cwbn6pumkk2;
        this.BsUTWEAMAI = dxDJysLV5r;
    }

    public final void DxDJysLV5r() {
        synchronized (this.R7N8DF4OVS) {
            try {
                if (!this.OooO0OO) {
                    DxDJysLV5r dxDJysLV5r = this.BsUTWEAMAI;
                    dxDJysLV5r.HISPj7KHQ7.post(new eyd3OXAZgV(dxDJysLV5r, this, 1));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }

    public final void HISPj7KHQ7() {
        C4019HISPj7KHQ7 hISPj7KHQ7;
        boolean z;
        synchronized (this.R7N8DF4OVS) {
            this.cWbN6pumKk = null;
            hISPj7KHQ7 = this.SJowARcXwM;
            this.SJowARcXwM = null;
            z = this.OooO00o;
        }
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.DxDJysLV5r.post(new Wja3o2vx62(hISPj7KHQ7, 2));
        }
        if (z) {
            C4007BsUTWEAMAI bsUTWEAMAI = this.Wja3o2vx62;
            bsUTWEAMAI.Wja3o2vx62.post(new C4008DxDJysLV5r(bsUTWEAMAI, 0));
            synchronized (this.R7N8DF4OVS) {
                try {
                    if (!this.OooO0OO) {
                        DxDJysLV5r dxDJysLV5r = this.BsUTWEAMAI;
                        dxDJysLV5r.HISPj7KHQ7.post(new eyd3OXAZgV(dxDJysLV5r, this, 0));
                    }
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
        } else {
            DxDJysLV5r();
        }
    }

    public final void Wja3o2vx62(cWbN6pumKk cwbn6pumkk) {
        Wja3o2vx62 wja3o2vx62;
        synchronized (this.R7N8DF4OVS) {
            wja3o2vx62 = this.cWbN6pumKk;
        }
        eyd3OXAZgV(cwbn6pumkk);
        if (wja3o2vx62 != null) {
            wja3o2vx62.SJowARcXwM();
        }
    }

    public final void eyd3OXAZgV(cWbN6pumKk cwbn6pumkk) {
        synchronized (this.R7N8DF4OVS) {
            try {
                if (!this.OooO0OO) {
                    this.OooO0OO = true;
                    DxDJysLV5r dxDJysLV5r = this.BsUTWEAMAI;
                    dxDJysLV5r.HISPj7KHQ7.post(new OooO00o(dxDJysLV5r, this, cwbn6pumkk, false, 4));
                }
            } catch (Throwable th) {
                while (true) {
                    throw th;
                }
            }
        }
    }
}
