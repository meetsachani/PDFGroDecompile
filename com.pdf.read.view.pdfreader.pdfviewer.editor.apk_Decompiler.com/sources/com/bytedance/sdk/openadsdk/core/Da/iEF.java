package com.bytedance.sdk.openadsdk.core.Da;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.sdk.openadsdk.core.VH;
import com.bytedance.sdk.openadsdk.core.model.nO;
import com.bytedance.sdk.openadsdk.core.vDE.rJU;
import com.bytedance.sdk.openadsdk.utils.Ayh;

public class iEF extends GestureDetector {
    private final Is Is;
    private final rJU vDE;

    public static class Is extends GestureDetector.SimpleOnGestureListener {
        boolean Is = false;

        public void Is() {
            this.Is = false;
        }

        public boolean onSingleTapUp(MotionEvent motionEvent) {
            this.Is = true;
            return super.onSingleTapUp(motionEvent);
        }

        public boolean vDE() {
            return this.Is;
        }
    }

    public iEF(Context context) {
        this(context, new Is());
    }

    public void Is() {
        this.Is.Is();
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        this.vDE.Is(motionEvent);
        return super.onTouchEvent(motionEvent);
    }

    public boolean vDE() {
        return this.Is.vDE();
    }

    public iEF(Context context, Is is) {
        super(context, is);
        this.Is = is;
        this.vDE = new rJU();
        setIsLongpressEnabled(false);
    }

    public nO Is(Context context, View view, View view2) {
        if (this.vDE == null) {
            return new nO.Is().Is();
        }
        return new nO.Is().rJU(this.vDE.Is).eV(this.vDE.vDE).EM(this.vDE.Eq).Eq(this.vDE.EM).vDE(this.vDE.eV).Is(this.vDE.rJU).vDE(Ayh.Is(view)).Is(Ayh.Is(view2)).Eq(Ayh.Eq(view)).EM(Ayh.Eq(view2)).EM(this.vDE.bTR).eV(this.vDE.Da).rJU(this.vDE.VH).Is(this.vDE.eAq).vDE(VH.vDE().Is() ? 1 : 2).Is("vessel").Is(Ayh.bTR(context)).Eq(Ayh.VH(context)).vDE(Ayh.Da(context)).Is();
    }
}
