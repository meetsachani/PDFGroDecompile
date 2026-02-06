package com.bytedance.sdk.component.adexpress.dynamic.dynamicview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.bytedance.sdk.component.adexpress.EM;
import com.bytedance.sdk.component.adexpress.EM.bTR;
import com.bytedance.sdk.component.adexpress.dynamic.EM.Da;

public class Xfp extends rJU {
    private int Is = 0;

    public Xfp(Context context, DynamicRootView dynamicRootView, Da da) {
        super(context, dynamicRootView, da);
        com.bytedance.sdk.component.adexpress.rJU.Xfp xfp = new com.bytedance.sdk.component.adexpress.rJU.Xfp(context, (AttributeSet) null);
        this.sWS = xfp;
        xfp.setTag(Integer.valueOf(getClickArea()));
        addView(this.sWS, getWidgetLayoutParams());
    }

    public boolean VH() {
        DynamicRootView dynamicRootView;
        super.VH();
        double vZ = this.eAq.vZ();
        if (!EM.vDE() || (vZ >= 0.0d && vZ <= 5.0d && ((dynamicRootView = this.Bm) == null || dynamicRootView.getRenderRequest() == null || this.Bm.getRenderRequest().nO() == 4))) {
            double d = (vZ < 0.0d || vZ > 5.0d) ? 5.0d : vZ;
            this.sWS.setVisibility(0);
            ((com.bytedance.sdk.component.adexpress.rJU.Xfp) this.sWS).Is(d, this.eAq.bTR(), (int) this.eAq.eV(), ((int) bTR.Is(this.PLq, (float) this.eAq.vDE())) + ((int) bTR.Is(this.PLq, (float) this.eAq.Is())) + ((int) bTR.Is(this.PLq, this.eAq.eV())));
            return true;
        }
        this.sWS.setVisibility(8);
        return true;
    }

    public FrameLayout.LayoutParams getWidgetLayoutParams() {
        int Is2 = (int) (bTR.Is(EM.Is(), bTR.Is(EM.Is(), (float) this.eAq.EM()) + ((float) this.eAq.Eq())) + (bTR.Is(EM.Is(), this.eAq.eV()) * 5.0f));
        if (this.bTR > Is2 && 4 == this.eAq.Da()) {
            this.Is = (this.bTR - Is2) / 2;
        }
        this.bTR = Is2;
        return new FrameLayout.LayoutParams(this.bTR, this.Da);
    }

    public void rJU() {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(this.bTR, this.Da);
        layoutParams.topMargin = this.nO;
        int i = this.VH + this.Is;
        layoutParams.leftMargin = i;
        layoutParams.setMarginStart(i);
        layoutParams.setMarginEnd(layoutParams.rightMargin);
        setLayoutParams(layoutParams);
    }
}
