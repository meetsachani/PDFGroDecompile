package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class vDE extends nO {
    public vDE(Context context) {
        this(context, (AttributeSet) null);
    }

    public Da Eq(Context context) {
        Da Eq = super.Eq(context);
        Eq.setTextColor(-1);
        return Eq;
    }

    public void Is(Context context) {
        eV eVVar = new eV(context);
        eVVar.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eVVar.setOrientation(1);
        addView(eVVar);
        Eq eq = new Eq(context);
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, 0);
        layoutParams.weight = 2.0f;
        eq.setLayoutParams(layoutParams);
        eVVar.addView(eq);
        Eq eV = eV(context);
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
        layoutParams3.weight = 1.0f;
        eVVar2.setLayoutParams(layoutParams3);
        eVVar2.setOrientation(1);
        eVVar2.setGravity(81);
        int vDE2 = Ayh.vDE(context, 16.0f);
        eVVar2.setPadding(vDE2, vDE2, vDE2, vDE2);
        eVVar.addView(eVVar2);
        bTR btr = new bTR(context);
        btr.setId(YWK.Gj);
        btr.setLayoutParams(new LinearLayout.LayoutParams(-2, Ayh.vDE(context, 40.0f)));
        btr.setGravity(17);
        eVVar2.addView(btr);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        bTR.setId(YWK.uiI);
        int vDE3 = Ayh.vDE(context, 35.0f);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(vDE3, vDE3);
        layoutParams4.addRule(20);
        layoutParams4.addRule(9);
        layoutParams4.addRule(15);
        this.Eq.setLayoutParams(layoutParams4);
        btr.addView(this.Eq);
        Da vDE4 = vDE(context);
        this.EM = vDE4;
        vDE4.setId(YWK.YOp);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, vDE * 2);
        int vDE5 = Ayh.vDE(context, 6.0f);
        layoutParams5.leftMargin = vDE5;
        layoutParams5.setMarginStart(vDE5);
        layoutParams5.addRule(1, this.Eq.getId());
        layoutParams5.addRule(17, this.Eq.getId());
        this.EM.setLayoutParams(layoutParams5);
        btr.addView(this.EM);
        Da Eq = Eq(context);
        this.eV = Eq;
        Eq.setId(YWK.qd);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, Ayh.vDE(context, 20.0f));
        layoutParams6.addRule(3, this.EM.getId());
        layoutParams6.addRule(8, this.Eq.getId());
        layoutParams6.addRule(17, this.Eq.getId());
        layoutParams6.addRule(1, this.Eq.getId());
        layoutParams6.leftMargin = vDE5;
        layoutParams6.setMarginStart(vDE5);
        this.eV.setLayoutParams(layoutParams6);
        btr.addView(this.eV);
        Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        LinearLayout.LayoutParams layoutParams7 = new LinearLayout.LayoutParams(-1, Ayh.vDE(context, 22.0f));
        layoutParams7.topMargin = vDE2;
        this.rJU.setLayoutParams(layoutParams7);
        eVVar2.addView(this.rJU);
    }

    public Da vDE(Context context) {
        Da vDE = super.vDE(context);
        vDE.setTextColor(-1);
        vDE.setTextSize(2, 13.0f);
        vDE.setText("Pangle");
        return vDE;
    }

    public vDE(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public vDE(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
