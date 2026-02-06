package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.HO;
import com.bytedance.sdk.component.adexpress.rJU.bTR;

public class EM extends uQ<bTR> {
    public EM(Context context, eV eVVar, com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr) {
        super(context, eVVar, btr);
        Is(btr);
    }

    private void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr) {
        this.Is = new bTR(this.vDE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, (float) btr.sO());
        this.Is.setLayoutParams(layoutParams);
        this.Is.setSlideText(this.EM.SFV());
        HO ho = this.Is;
        if (ho instanceof bTR) {
            ((bTR) ho).setButtonText(this.EM.nO());
        }
    }

    public void EM() {
    }

    public void vDE() {
        this.Is.vDE();
    }

    public void Is() {
        this.Is.Is();
    }
}
