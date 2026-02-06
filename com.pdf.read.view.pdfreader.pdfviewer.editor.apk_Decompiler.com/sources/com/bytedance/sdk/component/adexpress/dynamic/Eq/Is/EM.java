package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;

public class EM implements View.OnTouchListener {
    private boolean Da;
    private float EM;
    private float Eq;
    private float Is;
    private boolean PLq;
    private Da VH;
    private float bTR;
    private boolean eV = true;
    private int nO;
    private float rJU;
    private float vDE;

    public EM(Da da, int i, boolean z) {
        this.VH = da;
        this.nO = i;
        this.PLq = z;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Da da;
        Da da2;
        Da da3;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
            this.rJU = motionEvent.getY();
            this.eV = true;
        } else if (action != 1) {
            if (action == 2) {
                float y = motionEvent.getY();
                this.bTR = y;
                if (Math.abs(y - this.rJU) > 10.0f) {
                    this.Da = true;
                }
                this.EM = motionEvent.getX();
                this.Eq = motionEvent.getY();
                if (Math.abs(this.EM - this.Is) > 8.0f || Math.abs(this.Eq - this.vDE) > 8.0f) {
                    this.eV = false;
                }
            }
        } else if (!this.Da && !this.eV) {
            return false;
        } else {
            if (this.PLq || (da3 = this.VH) == null) {
                int vDE2 = bTR.vDE(com.bytedance.sdk.component.adexpress.EM.Is(), Math.abs(this.bTR - this.rJU));
                if (this.bTR - this.rJU < 0.0f && vDE2 > this.nO && (da2 = this.VH) != null) {
                    da2.Is();
                } else if (this.eV && (da = this.VH) != null) {
                    da.Is();
                }
            } else {
                da3.Is();
            }
        }
        return true;
    }
}
