package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.eV.bTR;
import com.bytedance.sdk.openadsdk.core.eV.eV;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.YWK;
import oOOO0O0O.o00oO0o.C3038OoooO;

public class EM extends nO {
    public EM(Context context) {
        this(context, (AttributeSet) null);
    }

    public void Is(Context context) {
        int vDE = Ayh.vDE(context, 10.0f);
        eV eVVar = new eV(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        eVVar.setLayoutParams(layoutParams);
        layoutParams.gravity = 17;
        eVVar.setOrientation(1);
        eVVar.setPadding(vDE, vDE, vDE, vDE);
        addView(eVVar);
        Eq eq = new Eq(context);
        LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams2.weight = 3.0f;
        eq.setLayoutParams(layoutParams2);
        eVVar.addView(eq);
        Eq eV = eV(context);
        this.Is = eV;
        eV.setId(YWK.Zs);
        this.Is.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eq.addView(this.Is);
        com.bytedance.sdk.openadsdk.core.eV.EM rJU = rJU(context);
        this.vDE = rJU;
        rJU.setId(YWK.rQ);
        this.vDE.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        eq.addView(this.vDE);
        PAGLogoView Da = Da(context);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 80;
        layoutParams3.leftMargin = vDE;
        layoutParams3.topMargin = vDE;
        layoutParams3.bottomMargin = vDE;
        Da.setLayoutParams(layoutParams3);
        eq.addView(Da);
        bTR btr = new bTR(context);
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(-1, 0);
        layoutParams4.weight = 1.0f;
        btr.setLayoutParams(layoutParams4);
        eVVar.addView(btr);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        int i = YWK.uiI;
        bTR.setId(i);
        int vDE2 = Ayh.vDE(context, 40.0f);
        this.Eq.setLayoutParams(C3038OoooO.BsUTWEAMAI(vDE2, vDE2, 15));
        btr.addView(this.Eq);
        Da vDE3 = vDE(context);
        this.EM = vDE3;
        vDE3.setId(YWK.YOp);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams5.addRule(15);
        layoutParams5.leftMargin = vDE;
        layoutParams5.setMarginStart(vDE);
        layoutParams5.addRule(1, i);
        layoutParams5.addRule(17, i);
        this.EM.setLayoutParams(layoutParams5);
        btr.addView(this.EM);
        Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 100.0f), Ayh.vDE(context, 32.0f));
        layoutParams6.addRule(11);
        layoutParams6.addRule(21);
        layoutParams6.addRule(15);
        this.rJU.setLayoutParams(layoutParams6);
        btr.addView(this.rJU);
    }

    public EM(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public EM(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
