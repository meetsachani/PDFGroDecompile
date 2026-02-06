package oOOO0O0O.o0OO;

import android.os.Handler;
import android.os.HandlerThread;
import com.five_corp.ad.internal.hub.global.d;
import com.five_corp.ad.internal.hub.global.e;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV;
import com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.vast.render.dec.Wja3o2vx62;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o0O00Ooo.C3711cWbN6pumKk;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OO0ooo.C4011SJowARcXwM;
import oOOO0O0O.o0OOOOOO.HISPj7KHQ7;
import oOOO0O0O.o0OOOOoO.C4037HISPj7KHQ7;

public final class OooO0O0 implements d, e {
    public final Handler BsUTWEAMAI;
    public final long DxDJysLV5r = 1000;
    public final C3711cWbN6pumKk HISPj7KHQ7;
    public HISPj7KHQ7 OyIbF7L6XB;
    public List R7N8DF4OVS;
    public C4037HISPj7KHQ7 SJowARcXwM;
    public final eyd3OXAZgV Wja3o2vx62;
    public long cWbN6pumKk;
    public final Wja3o2vx62 eyd3OXAZgV;

    public OooO0O0(C3711cWbN6pumKk cwbn6pumkk, eyd3OXAZgV eyd3oxazgv, Wja3o2vx62 wja3o2vx62) {
        HandlerThread handlerThread = new HandlerThread("signal collector worker thread");
        handlerThread.start();
        this.HISPj7KHQ7 = cwbn6pumkk;
        this.Wja3o2vx62 = eyd3oxazgv;
        this.eyd3OXAZgV = wja3o2vx62;
        this.BsUTWEAMAI = new Handler(handlerThread.getLooper());
        this.R7N8DF4OVS = new ArrayList();
        this.cWbN6pumKk = 0;
        this.SJowARcXwM = new C4037HISPj7KHQ7(new ArrayList(), false, 300000, false, false, Collections.emptyList(), new oOOO0O0O.o0OO0oO0.Wja3o2vx62());
        this.OyIbF7L6XB = null;
    }

    public final void HISPj7KHQ7() {
        ArrayList arrayList = new ArrayList();
        for (OyIbF7L6XB oyIbF7L6XB : this.R7N8DF4OVS) {
            long j = oyIbF7L6XB.Wja3o2vx62;
            this.HISPj7KHQ7.getClass();
            if (j < System.currentTimeMillis()) {
                oyIbF7L6XB.DxDJysLV5r.a(new cWbN6pumKk(n.LOAD_AD_ERROR_SIGNAL_COLLECT_TIMEOUT, (String) null, (Throwable) null));
            } else {
                arrayList.add(oyIbF7L6XB);
            }
        }
        this.R7N8DF4OVS = arrayList;
        if (!arrayList.isEmpty()) {
            this.BsUTWEAMAI.postDelayed(new C3381OooO0Oo(this, 23), this.DxDJysLV5r);
        }
    }

    public final void a(C4011SJowARcXwM sJowARcXwM) {
        this.BsUTWEAMAI.post(new C3419BsUTWEAMAI(16, this, sJowARcXwM));
    }

    public final void a(HISPj7KHQ7 hISPj7KHQ7) {
        this.BsUTWEAMAI.post(new C3419BsUTWEAMAI(17, this, hISPj7KHQ7));
    }
}
