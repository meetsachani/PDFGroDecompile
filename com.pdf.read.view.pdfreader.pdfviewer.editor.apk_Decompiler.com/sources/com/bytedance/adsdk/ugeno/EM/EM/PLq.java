package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.bTR.Eq;
import com.bytedance.adsdk.ugeno.bTR.VH;

public class PLq extends Eq implements VH.Is {
    private int PLq = 500;
    private boolean eAq;
    private Handler vZ = new VH(Looper.getMainLooper(), this);

    public PLq(Context context) {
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
        com.bytedance.adsdk.ugeno.EM.PLq pLq;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.vZ.sendEmptyMessageDelayed(1102, (long) this.PLq);
        } else if (action != 1) {
            if (action == 3) {
                Handler handler = this.vZ;
                if (handler != null) {
                    handler.removeMessages(1102);
                }
                this.eAq = false;
            }
        } else if (!this.eAq || (pLq = this.Is) == null) {
            Handler handler2 = this.vZ;
            if (handler2 != null) {
                handler2.removeMessages(1102);
            }
            this.eAq = false;
            return false;
        } else {
            pLq.Is(this.vDE, this.rJU, this.Eq.vDE());
            this.eAq = false;
            Handler handler3 = this.vZ;
            if (handler3 != null) {
                handler3.removeMessages(1102);
            }
            return true;
        }
        return true;
    }

    public void Is(Message message) {
        if (message.what == 1102) {
            this.eAq = true;
            Handler handler = this.vZ;
            if (handler != null) {
                handler.removeMessages(1102);
            }
        }
    }
}
