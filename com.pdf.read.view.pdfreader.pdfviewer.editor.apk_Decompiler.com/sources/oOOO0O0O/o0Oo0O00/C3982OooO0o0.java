package oOOO0O0O.o0OO0o00;

import android.os.Handler;
import android.os.Looper;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.internal.hub.ad_instance.c;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o0OOO0Oo.C4017HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OO0o00.OooO0o0  reason: case insensitive filesystem */
public final class C3982OooO0o0 implements c {
    public final AtomicReference BsUTWEAMAI = new AtomicReference((Object) null);
    public final AtomicReference DxDJysLV5r = new AtomicReference((Object) null);
    public final FiveAdInterface HISPj7KHQ7;
    public final AtomicReference R7N8DF4OVS = new AtomicReference((Object) null);
    public final Handler SJowARcXwM;
    public final AtomicReference Wja3o2vx62 = new AtomicReference((Object) null);
    public final C4017HISPj7KHQ7 cWbN6pumKk;
    public final AtomicReference eyd3OXAZgV = new AtomicReference((Object) null);

    public C3982OooO0o0(FiveAdInterface fiveAdInterface, C4017HISPj7KHQ7 hISPj7KHQ7) {
        this.HISPj7KHQ7 = fiveAdInterface;
        this.cWbN6pumKk = hISPj7KHQ7;
        this.SJowARcXwM = new Handler(Looper.getMainLooper());
    }

    public final void HISPj7KHQ7() {
        C4017HISPj7KHQ7 hISPj7KHQ7 = this.cWbN6pumKk;
        hISPj7KHQ7.R7N8DF4OVS.OooOOo0(this);
        hISPj7KHQ7.cWbN6pumKk.OooOOo0(this);
    }

    public final void b() {
        this.SJowARcXwM.post(new OooO0OO(this, 2));
    }
}
