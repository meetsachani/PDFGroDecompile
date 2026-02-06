package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;

public class rJU implements View.OnTouchListener {
    private static int Eq = 10;
    private boolean EM;
    private float Is;
    private Da eV;
    private float vDE;

    public rJU(Da da) {
        this.eV = da;
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.Is = motionEvent.getX();
            this.vDE = motionEvent.getY();
        } else if (action != 1) {
            if (action == 2) {
                float x = motionEvent.getX();
                float y = motionEvent.getY();
                if (Math.abs(x - this.Is) >= ((float) Eq) || Math.abs(y - this.vDE) >= ((float) Eq)) {
                    this.EM = true;
                }
            } else if (action == 3) {
                this.EM = false;
            }
        } else if (this.EM) {
            this.EM = false;
            return false;
        } else {
            float x2 = motionEvent.getX();
            float y2 = motionEvent.getY();
            if (Math.abs(x2 - this.Is) >= ((float) Eq) || Math.abs(y2 - this.vDE) >= ((float) Eq)) {
                this.EM = false;
            } else {
                Da da = this.eV;
                if (da != null) {
                    da.Is();
                }
            }
        }
        return true;
    }
}
