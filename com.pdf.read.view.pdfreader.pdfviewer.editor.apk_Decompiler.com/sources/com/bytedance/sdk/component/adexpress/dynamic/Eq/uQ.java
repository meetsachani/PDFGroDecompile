package com.bytedance.sdk.component.adexpress.dynamic.Eq;

import android.content.Context;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.dynamic.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.dynamicview.eV;
import com.bytedance.sdk.component.adexpress.rJU.HO;

public class uQ<E extends HO> implements bTR<E> {
    protected bTR EM;
    protected eV Eq;
    protected HO Is;
    protected int eV;
    protected Context vDE;

    public uQ(Context context, eV eVVar, bTR btr, int i) {
        this.eV = i;
        this.vDE = context;
        this.Eq = eVVar;
        this.EM = btr;
        EM();
    }

    public void EM() {
        this.Is = new HO(this.vDE, this.EM.oGK());
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, 200.0f));
        layoutParams.gravity = 81;
        layoutParams.bottomMargin = (int) com.bytedance.sdk.component.adexpress.EM.bTR.Is(this.vDE, (float) (100 - this.eV));
        this.Is.setLayoutParams(layoutParams);
        try {
            this.Is.setGuideText(this.EM.SFV());
        } catch (Throwable unused) {
        }
    }

    public void Is() {
        this.Is.Is();
    }

    /* renamed from: eV */
    public E Eq() {
        return this.Is;
    }

    public void vDE() {
        this.Is.vDE();
    }

    public uQ(Context context, eV eVVar, bTR btr) {
        this(context, eVVar, btr, 0);
    }
}
