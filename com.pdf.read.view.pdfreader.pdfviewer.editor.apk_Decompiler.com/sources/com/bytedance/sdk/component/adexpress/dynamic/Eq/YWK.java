package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.feP;

public class YWK implements bTR {
    private bTR EM;
    private eV Eq;
    private feP Is;
    private Context vDE;

    public YWK(Context context, eV eVVar, bTR btr) {
        this.vDE = context;
        this.Eq = eVVar;
        this.EM = btr;
        EM();
    }

    private void EM() {
        this.Is = new feP(this.vDE);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, 120.0f));
        layoutParams.gravity = 17;
        this.Is.setLayoutParams(layoutParams);
        this.Is.setClipChildren(false);
        this.Is.setGuideText(this.EM.SFV());
        eV eVVar = this.Eq;
        if (eVVar != null) {
            this.Is.setOnClickListener((View.OnClickListener) eVVar.getDynamicClickListener());
        }
    }

    public ViewGroup Eq() {
        return this.Is;
    }

    public void Is() {
        feP fep = this.Is;
        if (fep != null) {
            fep.Is();
        }
    }

    public void vDE() {
        feP fep = this.Is;
        if (fep != null) {
            fep.vDE();
        }
    }
}
