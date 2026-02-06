package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.vDE;

public class Is implements bTR {
    private vDE Is;

    public Is(Context context, eV eVVar, bTR btr) {
        double vH = btr.vH();
        double d = 1.0d;
        vH = vH == 0.0d ? 1.0d : vH;
        double cW = btr.cW();
        d = cW != 0.0d ? cW : d;
        int dynamicWidth = (int) (((double) eVVar.getDynamicWidth()) * 0.32d * vH);
        int dynamicWidth2 = (int) (((double) eVVar.getDynamicWidth()) * 0.32d * d);
        this.Is = new vDE(context, dynamicWidth, dynamicWidth2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dynamicWidth, dynamicWidth2);
        layoutParams.gravity = 17;
        layoutParams.topMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, (float) (btr.Lv() - 7));
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, (float) (btr.Hnc() - 3));
        this.Is.setLayoutParams(layoutParams);
    }

    public ViewGroup Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.vDE();
    }
}
