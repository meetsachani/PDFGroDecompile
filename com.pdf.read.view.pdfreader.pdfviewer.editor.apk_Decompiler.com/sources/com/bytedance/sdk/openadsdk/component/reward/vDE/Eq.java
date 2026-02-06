package com.bytedance.sdk.openadsdk.component.reward.vDE;

import android.content.Context;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.component.reward.Is.Is;
import com.bytedance.sdk.openadsdk.component.reward.view.VH;
import com.bytedance.sdk.openadsdk.component.reward.view.rJU;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.model.ID;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Eq extends vDE {
    public Eq(Is is) {
        super(is);
    }

    private void vDE(VH vh) {
        if (vh != null) {
            Context context = vh.getContext();
            eV eVVar = new eV(context);
            eVVar.setOrientation(1);
            vh.addView(eVVar, new FrameLayout.LayoutParams(-1, -1));
            com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(context);
            eq.setId(YWK.JB);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
            layoutParams.weight = 100.0f;
            eVVar.addView(eq, layoutParams);
            com.bytedance.sdk.openadsdk.core.eV.Eq eq2 = new com.bytedance.sdk.openadsdk.core.eV.Eq(context);
            eq2.setId(YWK.nO);
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams2.gravity = 17;
            eq.addView(eq2, layoutParams2);
            eq2.addView(vDE.Is(context));
            if (!(this.vDE.sLi() == 3 || this.vDE.sLi() == 5)) {
                EM em = new EM(context);
                em.setId(YWK.vB);
                em.setVisibility(8);
                em.setBackground(com.bytedance.sdk.openadsdk.core.widget.EM.Is());
                FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(Ayh.vDE(context, 28.0f), Ayh.vDE(context, 28.0f));
                layoutParams3.gravity = 8388693;
                layoutParams3.rightMargin = Ayh.vDE(context, 20.0f);
                layoutParams3.bottomMargin = Ayh.vDE(context, 10.0f);
                eq.addView(em, layoutParams3);
            }
            com.bytedance.sdk.openadsdk.core.eV.Eq eq3 = new com.bytedance.sdk.openadsdk.core.eV.Eq(context);
            eq3.setId(YWK.ySz);
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
            layoutParams4.weight = 0.0f;
            eVVar.addView(eq3, layoutParams4);
            eq3.addView(EM.Is(context, this.Is.vDE));
            rJU.Is(eq3, this.vDE);
            rJU.Is(eq);
        }
    }

    public void Is(FrameLayout frameLayout) {
    }

    public void bTR() {
    }

    public boolean eV() {
        return false;
    }

    public boolean rJU() {
        return true;
    }

    public static boolean Is(feP fep) {
        ID.Eq(fep);
        return ID.Eq(fep);
    }

    public void Is(VH vh) {
        vDE(vh);
    }
}
