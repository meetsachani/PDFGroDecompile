package com.bytedance.sdk.openadsdk.core.widget;

import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class ID {
    /* access modifiers changed from: private */
    public boolean Da = true;
    /* access modifiers changed from: private */
    public float EM;
    /* access modifiers changed from: private */
    public boolean Eq = false;
    /* access modifiers changed from: private */
    public final Is Is;
    /* access modifiers changed from: private */
    public boolean PLq;
    /* access modifiers changed from: private */
    public boolean VH = false;
    /* access modifiers changed from: private */
    public int bTR;
    /* access modifiers changed from: private */
    public float eV;
    private final View.OnTouchListener nO = new View.OnTouchListener() {
        public boolean onTouch(View view, MotionEvent motionEvent) {
            if (ID.this.Is.iEF()) {
                return !ID.this.Eq;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            int action = motionEvent.getAction();
            if (action == 0) {
                ID id = ID.this;
                boolean unused = id.PLq = id.Is(motionEvent);
                float unused2 = ID.this.EM = x;
                float unused3 = ID.this.eV = y;
                int unused4 = ID.this.rJU = (int) x;
                int unused5 = ID.this.bTR = (int) y;
                boolean unused6 = ID.this.Da = true;
                if (ID.this.Is != null && ID.this.Eq) {
                    ID.this.Is.Is(view, true);
                }
            } else if (action == 1) {
                if (Math.abs(x - ((float) ID.this.rJU)) > 20.0f || Math.abs(y - ((float) ID.this.bTR)) > 20.0f) {
                    boolean unused7 = ID.this.Da = false;
                }
                boolean unused8 = ID.this.Da = true;
                boolean unused9 = ID.this.VH = false;
                float unused10 = ID.this.EM = 0.0f;
                float unused11 = ID.this.eV = 0.0f;
                int unused12 = ID.this.rJU = 0;
                if (ID.this.Is != null) {
                    ID.this.Is.Is(view, ID.this.Da);
                }
                boolean unused13 = ID.this.PLq = false;
            } else if (action == 3) {
                boolean unused14 = ID.this.PLq = false;
            }
            return !ID.this.Eq;
        }
    };
    /* access modifiers changed from: private */
    public int rJU;
    private final boolean vDE = false;

    public interface Is {
        void Is(View view, boolean z);

        boolean iEF();
    }

    public ID(Is is) {
        this.Is = is;
    }

    public void Is(View view) {
        if (view != null) {
            view.setOnTouchListener(this.nO);
        }
    }

    public void Is(boolean z) {
        this.Eq = z;
    }

    /* access modifiers changed from: private */
    public boolean Is(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 0) {
            return false;
        }
        int Eq2 = Ayh.Eq(uQ.Is().getApplicationContext());
        int eV2 = Ayh.eV(uQ.Is().getApplicationContext());
        float rawX = motionEvent.getRawX();
        float rawY = motionEvent.getRawY();
        float f = (float) Eq2;
        if (rawX <= f * 0.01f || rawX >= f * 0.99f) {
            return true;
        }
        float f2 = (float) eV2;
        if (rawY <= 0.01f * f2 || rawY >= f2 * 0.99f) {
            return true;
        }
        return false;
    }
}
