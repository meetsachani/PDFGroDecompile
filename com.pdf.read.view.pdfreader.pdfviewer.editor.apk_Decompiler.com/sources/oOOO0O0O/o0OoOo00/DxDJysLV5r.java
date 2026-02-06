package oOOO0O0O.o0OOOO00;

import android.util.Log;
import com.moloco.sdk.internal.publisher.R7N8DF4OVS;
import java.util.Iterator;
import oOOO0O0O.o0OO0Ooo.C3968OooO0oO;
import oOOO0O0O.o0OO0o00.HISPj7KHQ7;
import oOOO0O0O.o0OO0o00.cWbN6pumKk;
import oOOO0O0O.o0OOOOo.C4030OooO0oo;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

public final /* synthetic */ class DxDJysLV5r implements Runnable {
    public final /* synthetic */ R7N8DF4OVS o0000OO;
    public final /* synthetic */ int o0000OO0 = 1;
    public final /* synthetic */ cWbN6pumKk o0000OOO;

    public /* synthetic */ DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, int i, cWbN6pumKk cwbn6pumkk) {
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = cwbn6pumkk;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                R7N8DF4OVS r7n8df4ovs = this.o0000OO;
                r7n8df4ovs.o0000OO = ((C8275HISPj7KHQ7) r7n8df4ovs.o0000OO).DxDJysLV5r(this.o0000OOO);
                return;
            default:
                cWbN6pumKk cwbn6pumkk = this.o0000OOO;
                C4030OooO0oo oooO0oo = (C4030OooO0oo) this.o0000OO.o0000OOo;
                oooO0oo.getClass();
                try {
                    cwbn6pumkk.getClass();
                    oooO0oo.o0000o0o = 1;
                    oooO0oo.o0000OOo.Wja3o2vx62(oooO0oo.getCurrentPositionMs(), cwbn6pumkk);
                    return;
                } catch (Throwable th) {
                    String stackTraceString = Log.getStackTraceString(th);
                    Iterator it2 = oooO0oo.o0000Oo0.OooO0O0.OooOOOo().iterator();
                    while (it2.hasNext()) {
                        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) it2.next();
                        C3968OooO0oO.Wja3o2vx62(6, hISPj7KHQ7.Wja3o2vx62, stackTraceString, hISPj7KHQ7.HISPj7KHQ7);
                    }
                    return;
                }
        }
    }

    public /* synthetic */ DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, cWbN6pumKk cwbn6pumkk) {
        this.o0000OO = r7n8df4ovs;
        this.o0000OOO = cwbn6pumkk;
    }
}
