package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.VH;

public class vDE implements View.OnTouchListener {
    private boolean EM;
    private long Eq;
    private float Is;
    private VH eV;
    private Da rJU;
    private float vDE;

    public vDE(VH vh, Da da) {
        this.eV = vh;
        this.rJU = da;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 2) {
                    float x = motionEvent.getX();
                    float y = motionEvent.getY();
                    if (Math.abs(x - this.Is) >= bTR.Is(EM.Is(), 10.0f) || Math.abs(y - this.vDE) >= bTR.Is(EM.Is(), 10.0f)) {
                        this.EM = true;
                    }
                }
            } else if (this.EM) {
                return false;
            } else {
                if (System.currentTimeMillis() - this.Eq >= 1500) {
                    Da da = this.rJU;
                    if (da != null) {
                        da.Is();
                    }
                }
            }
            this.eV.rJU();
        } else {
            this.Eq = System.currentTimeMillis();
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
            this.eV.eV();
        }
        return true;
    }
}
