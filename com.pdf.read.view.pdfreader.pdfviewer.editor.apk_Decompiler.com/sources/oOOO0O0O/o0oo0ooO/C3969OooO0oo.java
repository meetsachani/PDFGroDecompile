package oOOO0O0O.o0OO0Ooo;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import com.five_corp.ad.AdActivity;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.n;
import com.moloco.sdk.acm.eventprocessing.Wja3o2vx62;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o0OO0o00.C3981OooO0Oo;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0OO0Ooo.OooO0oo  reason: case insensitive filesystem */
public final /* synthetic */ class C3969OooO0oo implements Runnable {
    public final /* synthetic */ HISPj7KHQ7 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C3969OooO0oo(HISPj7KHQ7 hISPj7KHQ7, int i) {
        this.o0000OO0 = i;
        this.o0000OO = hISPj7KHQ7;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                HISPj7KHQ7 hISPj7KHQ7 = this.o0000OO;
                Context context = hISPj7KHQ7.HISPj7KHQ7;
                if (OooO0O0.o0000OOO == null) {
                    OooO0O0.o0000OOO = new Wja3o2vx62(27);
                }
                Wja3o2vx62 wja3o2vx62 = OooO0O0.o0000OOO;
                if (((HISPj7KHQ7) wja3o2vx62.o0000OOO) != null) {
                    hISPj7KHQ7.Wja3o2vx62(0, new cWbN6pumKk(n.AD_ACTIVITY_LAUNCHER_ALREADY_LAUNCHING, (String) null, (Throwable) null));
                    return;
                }
                wja3o2vx62.o0000OOO = hISPj7KHQ7;
                ((Handler) wja3o2vx62.o0000OO).postDelayed(new C3381OooO0Oo(wja3o2vx62, 25), 1000);
                try {
                    context.startActivity(new Intent(context, AdActivity.class).setFlags(268435456));
                    return;
                } catch (Exception e) {
                    hISPj7KHQ7.Wja3o2vx62(0, new cWbN6pumKk(n.AD_ACTIVITY_LAUNCHER_START_ACTIVITY_FAILED, (String) null, e));
                    wja3o2vx62.o0000OOO = null;
                    return;
                }
            case 1:
                this.o0000OO.OyIbF7L6XB();
                return;
            default:
                HISPj7KHQ7 hISPj7KHQ72 = this.o0000OO;
                if (hISPj7KHQ72.OooOOO0 != null) {
                    int currentPositionMs = hISPj7KHQ72.SJowARcXwM.getCurrentPositionMs();
                    hISPj7KHQ72.eyd3OXAZgV();
                    oOOO0O0O.o0OOO00.Wja3o2vx62 wja3o2vx622 = hISPj7KHQ72.OooOOO0;
                    if (!wja3o2vx622.OooO0Oo.getAndSet(true)) {
                        wja3o2vx622.cWbN6pumKk.removeAllViews();
                        wja3o2vx622.OooO0O0 = null;
                        wja3o2vx622.OooO0OO = null;
                        wja3o2vx622.HISPj7KHQ7.finish();
                    }
                    hISPj7KHQ72.OooOOO0 = null;
                    double d = hISPj7KHQ72.OooOO0O;
                    C3981OooO0Oo oooO0Oo = hISPj7KHQ72.OooO0o;
                    oooO0Oo.HISPj7KHQ7.post(new oOOO0O0O.o0OO0o00.OooO0O0(oooO0Oo, (long) currentPositionMs, d, 9));
                    return;
                }
                return;
        }
    }
}
