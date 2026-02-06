package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.artifex.sonui.editor.R;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.Dv;
import com.bytedance.sdk.component.adexpress.rJU.HO;
import com.bytedance.sdk.component.adexpress.rJU.ySz;
import org.json.JSONObject;

public class rJU extends uQ<com.bytedance.sdk.component.adexpress.rJU.rJU> {
    public rJU(Context context, eV eVVar, bTR btr, int i, int i2, int i3, JSONObject jSONObject) {
        super(context, eVVar, btr);
        this.vDE = context;
        this.EM = btr;
        this.Eq = eVVar;
        Is(i, i2, i3, jSONObject, btr);
    }

    private void Is(int i, int i2, int i3, JSONObject jSONObject, bTR btr) {
        this.Is = new com.bytedance.sdk.component.adexpress.rJU.rJU(this.vDE, i, i2, i3, jSONObject);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, 300.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, (float) (btr.sO() > 0 ? btr.sO() : EM.vDE() ? 0 : R.styleable.AppCompatTheme_windowNoTitle));
        this.Is.setLayoutParams(layoutParams);
        this.Is.setClipChildren(false);
        this.Is.setSlideText(this.EM.SFV());
        HO ho = this.Is;
        if (ho instanceof com.bytedance.sdk.component.adexpress.rJU.rJU) {
            ((com.bytedance.sdk.component.adexpress.rJU.rJU) ho).setShakeText(this.EM.sIi());
            final ySz shakeView = ((com.bytedance.sdk.component.adexpress.rJU.rJU) this.Is).getShakeView();
            if (shakeView != null) {
                shakeView.setOnShakeViewListener(new Dv.Is() {
                });
                shakeView.setOnClickListener((View.OnClickListener) this.Eq.getDynamicClickListener());
            }
        }
    }

    public void EM() {
    }
}
