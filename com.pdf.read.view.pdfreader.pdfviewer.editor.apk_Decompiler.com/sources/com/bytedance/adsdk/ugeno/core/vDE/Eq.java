package com.bytedance.adsdk.ugeno.core.vDE;

import android.content.Context;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.bytedance.adsdk.ugeno.core.sWS;
import com.bytedance.adsdk.ugeno.core.vZ;

public class Eq {
    private Context EM;
    private vZ Eq;
    private float Is;
    private boolean eV;
    private final int rJU;
    private float vDE;

    public Eq(Context context, vZ vZVar) {
        this.EM = context;
        this.Eq = vZVar;
        this.rJU = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public boolean Is(sWS sws, com.bytedance.adsdk.ugeno.vDE.Eq eq, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.Is) >= ((float) this.rJU) || Math.abs(y - this.vDE) >= ((float) this.rJU)) {
                    this.eV = true;
                }
            } else if (action == 3) {
                this.eV = false;
            }
        } else if (this.eV) {
            this.eV = false;
            return false;
        } else {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.Is) >= ((float) this.rJU) || Math.abs(y2 - this.vDE) >= ((float) this.rJU)) {
                this.eV = false;
            } else if (sws != null) {
                sws.Is(this.Eq, (sWS.vDE) eq, (sWS.Is) eq);
                return true;
            }
        }
        return true;
    }
}
