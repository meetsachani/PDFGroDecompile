package oOOO0O0O.o0OOOOO0;

import android.os.Handler;
import android.os.Looper;
import java.util.ArrayList;
import java.util.TimerTask;
import oOOO0O0O.OooOO0.OooOOO0;
import oOOO0O0O.o0OO0oo0.R7N8DF4OVS;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.oO0000oO.SJowARcXwM;

public final class eyd3OXAZgV extends TimerTask {
    public final /* synthetic */ Object o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(Object obj, int i) {
        this.o0000OO0 = i;
        this.o0000OO = obj;
    }

    public final void run() {
        ArrayList arrayList;
        switch (this.o0000OO0) {
            case 0:
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.o0000OO;
                synchronized (dxDJysLV5r.HISPj7KHQ7) {
                    try {
                        R7N8DF4OVS r7n8df4ovs = dxDJysLV5r.DxDJysLV5r;
                        r7n8df4ovs.getClass();
                        arrayList = new ArrayList();
                        r7n8df4ovs.Wja3o2vx62(arrayList);
                        if (dxDJysLV5r.BsUTWEAMAI != null && arrayList.isEmpty()) {
                            dxDJysLV5r.BsUTWEAMAI.cancel();
                            dxDJysLV5r.BsUTWEAMAI = null;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                            break;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    dxDJysLV5r.Wja3o2vx62.post(new OooOOO0(1, arrayList));
                    return;
                }
                return;
            default:
                new Handler(Looper.getMainLooper()).post(new Wja3o2vx62((SJowARcXwM) this.o0000OO, 10));
                return;
        }
    }
}
