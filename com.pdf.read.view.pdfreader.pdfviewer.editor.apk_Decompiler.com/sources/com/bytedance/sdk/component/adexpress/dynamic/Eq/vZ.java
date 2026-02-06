package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.sWS;

public class vZ implements bTR {
    private sWS Is;

    public vZ(Context context, eV eVVar, bTR btr) {
        this.Is = new sWS(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(eVVar.getDynamicHeight(), eVVar.getDynamicHeight());
        layoutParams.gravity = 8388629;
        this.Is.setLayoutParams(layoutParams);
    }

    /* renamed from: EM */
    public sWS Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.vDE();
    }
}
