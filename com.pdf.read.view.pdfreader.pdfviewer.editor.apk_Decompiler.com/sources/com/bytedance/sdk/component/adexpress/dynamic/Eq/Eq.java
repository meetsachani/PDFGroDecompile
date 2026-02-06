package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.rJU.eV;

public class Eq implements bTR {
    eV Is;

    public Eq(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV eVVar, bTR btr) {
        this.Is = new eV(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(eVVar.getDynamicHeight(), eVVar.getDynamicHeight());
        layoutParams.gravity = 17;
        this.Is.setLayoutParams(layoutParams);
    }

    /* renamed from: EM */
    public eV Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.vDE();
    }
}
