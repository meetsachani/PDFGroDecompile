package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.YWK;

public class Bm implements bTR<YWK> {
    private YWK Is;

    public Bm(Context context, eV eVVar, bTR btr) {
        this.Is = new YWK(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, 180.0f), (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, 180.0f));
        layoutParams.gravity = 17;
        layoutParams.leftMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(context, 20.0f);
        this.Is.setLayoutParams(layoutParams);
        this.Is.setGuideText(btr.SFV());
    }

    /* renamed from: EM */
    public YWK Eq() {
        return this.Is;
    }

    public void Is() {
        this.Is.Is();
    }

    public void vDE() {
        this.Is.vDE();
    }
}
