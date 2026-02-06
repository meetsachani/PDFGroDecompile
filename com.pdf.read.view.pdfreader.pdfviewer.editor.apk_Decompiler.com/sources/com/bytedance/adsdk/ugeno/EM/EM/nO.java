package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import com.bytedance.adsdk.ugeno.bTR.VH;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;

public class nO extends Eq implements VH.Is {
    private int Bm = 0;
    private int PLq;
    private int eAq = 0;
    private Handler vZ = new VH(Looper.getMainLooper(), this);

    public nO(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        Map<String, String> map = this.eV;
        if (map != null) {
            int Is = Eq.Is(map.get("loop"), 0);
            this.PLq = Is;
            if (Is <= 0) {
                this.Bm = -1;
            } else {
                this.Bm = Is;
            }
            this.eAq = Eq.Is(this.eV.get(IronSourceConstants.EVENTS_DURATION), 0);
        }
        this.vZ.sendEmptyMessageDelayed(1001, (long) this.eAq);
        return true;
    }

    public void Is(Message message) {
        int i;
        int i2;
        if (message.what == 1001) {
            Log.d("UGBaseEventMonitor", "handleMsg: execute timer event" + this.Bm);
            this.Is.Is(this.vDE, this.rJU, this.Eq.vDE());
            int i3 = this.Bm + -1;
            this.Bm = i3;
            if (i3 < 0 && (i2 = this.eAq) != 0) {
                this.vZ.sendEmptyMessageDelayed(1001, (long) i2);
            } else if (i3 <= 0 || (i = this.eAq) == 0) {
                this.vZ.removeMessages(1001);
            } else {
                this.vZ.sendEmptyMessageDelayed(1001, (long) i);
            }
        }
    }
}
