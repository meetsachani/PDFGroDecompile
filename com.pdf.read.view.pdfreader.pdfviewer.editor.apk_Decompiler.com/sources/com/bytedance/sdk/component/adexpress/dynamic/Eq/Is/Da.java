package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;

public class Da implements View.OnTouchListener {
    private float EM;
    private final int Eq = 10;
    private final com.bytedance.sdk.component.adexpress.dynamic.Eq.Da Is;
    private float bTR;
    private float eV;
    private float rJU;
    private final boolean vDE;

    public Da(com.bytedance.sdk.component.adexpress.dynamic.Eq.Da da, boolean z) {
        this.Is = da;
        this.vDE = z;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        com.bytedance.sdk.component.adexpress.dynamic.Eq.Da da;
        com.bytedance.sdk.component.adexpress.dynamic.Eq.Da da2;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.EM = motionEvent.getX();
            this.eV = motionEvent.getY();
            new StringBuilder(", mStartY: ").append(this.eV);
        } else if (action == 1) {
            this.rJU = motionEvent.getX();
            this.bTR = motionEvent.getY();
            new StringBuilder(", mEndY: ").append(this.bTR);
            if (this.vDE || (da2 = this.Is) == null) {
                float f = this.rJU - this.EM;
                float f2 = this.bTR - this.eV;
                if (((float) bTR.vDE(EM.Is(), Math.abs((float) Math.sqrt((double) ((f2 * f2) + (f * f)))))) > 10.0f && (da = this.Is) != null) {
                    da.Is();
                }
            } else {
                da2.Is();
            }
        }
        return true;
    }
}
