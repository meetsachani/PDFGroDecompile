package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.rJU.Da;
import com.bytedance.sdk.component.adexpress.rJU.HO;
import com.bytedance.sdk.component.adexpress.rJU.bTR;

public class eV extends uQ<bTR> {
    public eV(Context context, com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV eVVar, com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr) {
        super(context, eVVar, btr);
        Is(btr);
    }

    private void Is(com.bytedance.sdk.component.adexpress.dynamic.EM.bTR btr) {
        this.Is = new Da(this.vDE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 81;
        this.Is.setLayoutParams(layoutParams);
        HO ho = this.Is;
        if (ho instanceof Da) {
            ((Da) ho).setButtonText(this.EM.SFV());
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
