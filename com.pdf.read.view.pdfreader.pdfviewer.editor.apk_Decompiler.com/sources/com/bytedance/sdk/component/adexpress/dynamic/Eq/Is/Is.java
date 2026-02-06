package com.bytedance.sdk.component.adexpress.dynamic.Eq.Is;

import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.sdk.component.adexpress.dynamic.Eq.Da;
import java.lang.ref.SoftReference;

public class Is implements View.OnTouchListener {
    private static int Eq = 10;
    private final int Da = 200;
    private Da EM;
    private float Is;
    private final int VH = 3;
    private long bTR = 0;
    private int eV = Eq;
    /* access modifiers changed from: private */
    public SoftReference<ViewGroup> nO = new SoftReference<>((Object) null);
    private RectF rJU = new RectF();
    private float vDE;

    public Is(Da da, int i, final ViewGroup viewGroup) {
        this.EM = da;
        if (i > 0) {
            this.eV = i;
        }
        if (viewGroup != null) {
            viewGroup.post(new Runnable() {
                public void run() {
                    SoftReference unused = Is.this.nO = new SoftReference(viewGroup);
                }
            });
        }
    }

    public boolean onTouch(View view, MotionEvent motionEvent) {
        Da da;
        int action = motionEvent.getAction();
        if (action == 0) {
            this.rJU = Is(this.nO.get());
            this.Is = motionEvent.getRawX();
            this.vDE = motionEvent.getRawY();
            this.bTR = System.currentTimeMillis();
        } else if (action == 1) {
            RectF rectF = this.rJU;
            if (rectF != null && !rectF.contains(this.Is, this.vDE)) {
                return false;
            }
            float rawX = motionEvent.getRawX();
            float rawY = motionEvent.getRawY();
            float abs = Math.abs(rawX - this.Is);
            float abs2 = Math.abs(rawY - this.vDE);
            int i = this.eV;
            if (abs >= ((float) i) && abs2 >= ((float) i)) {
                Da da2 = this.EM;
                if (da2 != null) {
                    da2.Is();
                }
            } else if ((System.currentTimeMillis() - this.bTR < 200 || (abs < 3.0f && abs2 < 3.0f)) && (da = this.EM) != null) {
                da.Is();
            }
        }
        return true;
    }

    private RectF Is(View view) {
        if (view == null) {
            return new RectF();
        }
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i = iArr[0];
        return new RectF((float) i, (float) iArr[1], (float) (view.getWidth() + i), (float) (view.getHeight() + iArr[1]));
    }
}
