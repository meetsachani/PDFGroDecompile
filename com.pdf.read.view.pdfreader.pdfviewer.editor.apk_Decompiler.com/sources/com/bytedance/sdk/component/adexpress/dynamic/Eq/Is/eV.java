package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;

public class eV implements View.OnTouchListener {
    private Da EM;
    private boolean Eq;
    private float Is;
    private int eV;
    private float vDE;

    public eV(Da da, int i) {
        this.EM = da;
        this.eV = i;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Da da;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.vDE = y;
                if (Math.abs(y - this.Is) > 10.0f) {
                    this.Eq = true;
                }
            }
        } else if (!this.Eq) {
            return false;
        } else {
            int vDE2 = bTR.vDE(EM.Is(), Math.abs(this.vDE - this.Is));
            if (this.vDE - this.Is < 0.0f && vDE2 > this.eV && (da = this.EM) != null) {
                da.Is();
                this.Is = 0.0f;
                this.vDE = 0.0f;
                this.Eq = false;
            }
        }
        return true;
    }
}
