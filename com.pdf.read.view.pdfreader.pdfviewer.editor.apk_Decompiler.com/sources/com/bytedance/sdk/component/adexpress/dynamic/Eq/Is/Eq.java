package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;

public class Eq implements View.OnTouchListener {
    private boolean Da;
    private float EM;
    private float Eq;
    private float Is;
    private boolean VH;
    private int bTR;
    private boolean eV;
    private Da rJU;
    private float vDE;

    public Eq(Da da) {
        this(da, 5);
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Da da;
        Da da2;
        Da da3;
        if (this.VH) {
            return true;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                this.EM = motionEvent.getX();
                this.Eq = motionEvent.getY();
                if (Math.abs(this.EM - this.Is) > 10.0f) {
                    this.eV = true;
                }
                if (Math.abs(this.EM - this.Is) > 8.0f || Math.abs(this.Eq - this.vDE) > 8.0f) {
                    this.Da = false;
                }
                int vDE2 = bTR.vDE(EM.Is(), Math.abs(this.EM - this.Is));
                if (this.EM > this.Is && vDE2 > this.bTR && (da3 = this.rJU) != null) {
                    da3.Is();
                    this.VH = true;
                }
            }
        } else if (!this.eV && !this.Da) {
            return false;
        } else {
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int vDE3 = bTR.vDE(EM.Is(), Math.abs(this.EM - this.Is));
            if (this.EM > this.Is && vDE3 > this.bTR && (da2 = this.rJU) != null) {
                da2.Is();
                this.VH = true;
            }
            float abs = Math.abs(x - this.Is);
            float abs2 = Math.abs(y - this.vDE);
            if ((abs < 8.0f || abs2 < 8.0f) && (da = this.rJU) != null) {
                da.vDE();
                this.VH = true;
            }
        }
        return true;
    }

    public Eq(Da da, int i) {
        this.bTR = 5;
        this.Da = true;
        this.rJU = da;
        if (i > 0) {
            this.bTR = i;
        }
    }
}
