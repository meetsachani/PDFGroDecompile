package com.bytedance.sdk.openadsdk.component.reward.view;

import android.graphics.Color;
import android.widget.FrameLayout;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.core.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class PLq extends eAq {
    public PLq(Is is) {
        super(is);
    }

    public boolean Is() {
        return false;
    }

    public void Is(int i, int i2) {
        super.Is(i, i2);
        if (feP.eV(this.EM) && this.EM.ZFE() == 3 && this.EM.Pal() == 0) {
            try {
                FrameLayout frameLayout = (FrameLayout) this.Eq.Ayh.findViewById(YWK.nO);
                frameLayout.setBackgroundColor(Color.parseColor("#000000"));
                if (this.EM.rXH() == 1) {
                    int vDE = Ayh.vDE(uQ.Is(), 90.0f);
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) frameLayout.getLayoutParams();
                    layoutParams.bottomMargin = vDE;
                    frameLayout.setLayoutParams(layoutParams);
                }
            } catch (Throwable unused) {
            }
        }
    }
}
