package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.EM.PLq;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import com.bytedance.adsdk.ugeno.bTR.VH;

public class eAq extends Eq implements VH.Is {
    private int PLq = 500;
    private Handler eAq = new VH(Looper.getMainLooper(), this);

    public eAq(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        this.PLq = Eq.Is(this.eV.get("delay"), 500);
        return Is(this.vDE, objArr[0]);
    }

    private boolean Is(com.bytedance.adsdk.ugeno.vDE.Eq eq, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.eAq.sendEmptyMessageDelayed(1101, (long) this.PLq);
            return false;
        } else if (action != 1 && action != 3) {
            return false;
        } else {
            this.eAq.removeMessages(1101);
            return false;
        }
    }

    public void Is(Message message) {
        if (message.what == 1101) {
            PLq pLq = this.Is;
            if (pLq != null) {
                pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
            }
            Handler handler = this.eAq;
            if (handler != null) {
                handler.removeMessages(1101);
            }
        }
    }
}
