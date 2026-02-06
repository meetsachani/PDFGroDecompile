package com.bytedance.adsdk.ugeno.EM.EM;

import android.content.Context;
import android.util.Log;
import android.view.MotionEvent;
import com.bytedance.adsdk.ugeno.EM.PLq;
import com.bytedance.adsdk.ugeno.core.vDE.Is;
import com.bytedance.adsdk.ugeno.vDE.Eq;

public class VH extends Eq {
    private Is Bm;
    private float PLq;
    private float eAq;
    private boolean vZ;

    public VH(Context context) {
        super(context);
    }

    public boolean Is(Object... objArr) {
        if (objArr == null || objArr.length <= 0) {
            return false;
        }
        Eq eq = this.vDE;
        if (eq != null && eq.Dr() && this.Bm == null) {
            this.Bm = new Is();
        }
        return Is(this.vDE, objArr[0]);
    }

    public boolean Is(Eq eq, MotionEvent motionEvent) {
        Is is = this.Bm;
        if (is != null) {
            if (is.Is(motionEvent)) {
                Log.d("GesThrough_UGTapEvent", "mockEvent，skip");
                return false;
            }
            this.Bm.Is(eq, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.PLq = motionEvent.getRawX();
            this.eAq = motionEvent.getRawY();
        } else if (action != 1) {
            if (action == 2) {
                float rawX = motionEvent.getRawX();
                float rawY = motionEvent.getRawY();
                if (Math.abs(rawX - this.PLq) >= 15.0f || Math.abs(rawY - this.eAq) >= 15.0f) {
                    this.vZ = true;
                }
            } else if (action == 3) {
                this.vZ = false;
            }
        } else if (this.vZ) {
            this.vZ = false;
            this.PLq = 0.0f;
            this.eAq = 0.0f;
            if (this.Bm != null) {
                Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                this.Bm.Is(eq);
            }
            return false;
        } else {
            float rawX2 = motionEvent.getRawX();
            float rawY2 = motionEvent.getRawY();
            if (Math.abs(rawX2 - this.PLq) >= 15.0f || Math.abs(rawY2 - this.eAq) >= 15.0f) {
                this.vZ = false;
                if (this.Bm != null) {
                    Log.d("GesThrough_UGTapEvent", "Non-tap event, need gesture through");
                    this.Bm.Is(eq);
                }
            } else {
                Log.d("GesThrough_UGTapEvent", "Tap event, direct handling");
                PLq pLq = this.Is;
                if (pLq != null) {
                    pLq.Is(eq, this.rJU, this.Eq.vDE());
                    this.PLq = 0.0f;
                    this.eAq = 0.0f;
                    return true;
                }
            }
        }
        return true;
    }
}
