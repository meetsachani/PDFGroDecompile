package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class Eq extends nO {
    public Eq(Context context) {
        this(context, (AttributeSet) null);
    }

    public void Is(Context context) {
        eV eVVar = new eV(context);
        eVVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eVVar.setOrientation(1);
        addView(eVVar);
        com.bytedance.sdk.openadsdk.core.eV.Eq eq = new com.bytedance.sdk.openadsdk.core.eV.Eq(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 337.0f;
        eq.setLayoutParams(layoutParams);
        eVVar.addView(eq);
        com.bytedance.sdk.openadsdk.core.eV.Eq eV = eV(context);
        this.Is = eV;
        eV.setId(YWK.Zs);
        this.Is.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eq.addView(this.Is);
        EM rJU = rJU(context);
        this.vDE = rJU;
        rJU.setId(YWK.rQ);
        this.vDE.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eq.addView(this.vDE);
        PAGLogoView Da = Da(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.gravity = 80;
        int vDE = Ayh.vDE(context, 10.0f);
        layoutParams2.leftMargin = vDE;
        layoutParams2.topMargin = vDE;
        layoutParams2.bottomMargin = vDE;
        Da.setLayoutParams(layoutParams2);
        eq.addView(Da);
        eV eVVar2 = new eV(context);
        LinearLayout.LayoutParams layoutParams3 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams3.weight = 263.0f;
        eVVar2.setLayoutParams(layoutParams3);
        eVVar2.setOrientation(1);
        eVVar2.setGravity(81);
        int vDE2 = Ayh.vDE(context, 16.0f);
        eVVar2.setPadding(vDE2, vDE2, vDE2, vDE2);
        eVVar.addView(eVVar2);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        bTR.setId(YWK.uiI);
        int vDE3 = Ayh.vDE(context, 45.0f);
        this.Eq.setLayoutParams(new LinearLayout.LayoutParams(vDE3, vDE3));
        eVVar2.addView(this.Eq);
        Da vDE4 = vDE(context);
        this.EM = vDE4;
        vDE4.setId(YWK.YOp);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams4.topMargin = Ayh.vDE(context, 4.0f);
        this.EM.setLayoutParams(layoutParams4);
        eVVar2.addView(this.EM);
        Da Eq = Eq(context);
        this.eV = Eq;
        Eq.setId(YWK.qd);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.topMargin = vDE;
        layoutParams5.bottomMargin = Ayh.vDE(context, 25.0f);
        this.eV.setLayoutParams(layoutParams5);
        eVVar2.addView(this.eV);
        Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        LinearLayout.LayoutParams layoutParams6 = new LinearLayout.LayoutParams(-1, Ayh.vDE(context, 32.0f));
        layoutParams6.topMargin = vDE2;
        this.rJU.setLayoutParams(layoutParams6);
        eVVar2.addView(this.rJU);
    }

    public Da vDE(Context context) {
        Da vDE = super.vDE(context);
        vDE.setTextColor(-1);
        return vDE;
    }

    public Eq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public Eq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
