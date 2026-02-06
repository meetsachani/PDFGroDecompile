package com.bytedance.sdk.openadsdk.Bm;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.bytedance.sdk.openadsdk.core.eV.Da;
import com.bytedance.sdk.openadsdk.core.eV.EM;
import com.bytedance.sdk.openadsdk.core.eV.Eq;
import com.bytedance.sdk.openadsdk.core.widget.PAGLogoView;
import com.bytedance.sdk.openadsdk.core.widget.uQ;
import com.bytedance.sdk.openadsdk.utils.Ayh;
import com.bytedance.sdk.openadsdk.utils.PLq;
import com.bytedance.sdk.openadsdk.utils.YWK;

public class bTR extends nO {
    public bTR(Context context) {
        this(context, (AttributeSet) null);
    }

    public Da EM(Context context) {
        Da EM = super.EM(context);
        EM.setBackground(PLq.Is(context, "tt_download_corner_bg"));
        EM.setTextSize(2, 14.0f);
        return EM;
    }

    public void Is(Context context) {
        int vDE = Ayh.vDE(context, 10.0f);
        int vDE2 = Ayh.vDE(context, 5.0f);
        int vDE3 = Ayh.vDE(context, 16.0f);
        int vDE4 = Ayh.vDE(context, 15.0f);
        com.bytedance.sdk.openadsdk.core.eV.bTR btr = new com.bytedance.sdk.openadsdk.core.eV.bTR(context);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        btr.setLayoutParams(layoutParams);
        addView(btr);
        Eq eV = eV(context);
        this.Is = eV;
        eV.setId(YWK.Zs);
        this.Is.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        btr.addView(this.Is);
        EM rJU = rJU(context);
        this.vDE = rJU;
        rJU.setId(YWK.rQ);
        this.vDE.setLayoutParams(new RelativeLayout.LayoutParams(-1, -1));
        btr.addView(this.vDE);
        com.bytedance.sdk.openadsdk.core.eV.bTR btr2 = new com.bytedance.sdk.openadsdk.core.eV.bTR(context);
        int i = YWK.Xr;
        btr2.setId(i);
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(-1, Ayh.vDE(context, 60.0f));
        layoutParams2.addRule(12);
        btr2.setBackgroundColor(Color.parseColor("#26000000"));
        btr2.setLayoutParams(layoutParams2);
        btr.addView(btr2);
        uQ bTR = bTR(context);
        this.Eq = bTR;
        int i2 = YWK.uiI;
        bTR.setId(i2);
        int vDE5 = Ayh.vDE(context, 50.0f);
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(vDE5, vDE5);
        layoutParams3.addRule(20);
        layoutParams3.addRule(9);
        layoutParams3.addRule(15);
        layoutParams3.leftMargin = vDE4;
        layoutParams3.setMarginStart(vDE4);
        this.Eq.setLayoutParams(layoutParams3);
        btr2.addView(this.Eq);
        Da vDE6 = vDE(context);
        this.EM = vDE6;
        vDE6.setId(YWK.YOp);
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(15);
        layoutParams4.leftMargin = vDE2;
        layoutParams4.setMarginStart(vDE2);
        layoutParams4.addRule(1, i2);
        layoutParams4.addRule(17, i2);
        this.EM.setLayoutParams(layoutParams4);
        btr2.addView(this.EM);
        Da EM = EM(context);
        this.rJU = EM;
        EM.setId(YWK.CM);
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(Ayh.vDE(context, 70.0f), Ayh.vDE(context, 36.0f));
        layoutParams5.addRule(21);
        layoutParams5.addRule(11);
        layoutParams5.addRule(15);
        layoutParams5.rightMargin = vDE4;
        layoutParams5.setMarginEnd(vDE4);
        this.rJU.setLayoutParams(layoutParams5);
        btr2.addView(this.rJU);
        PAGLogoView Da = Da(context);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(2, i);
        layoutParams6.leftMargin = vDE3;
        layoutParams6.bottomMargin = vDE;
        Da.setLayoutParams(layoutParams6);
        btr.addView(Da);
    }

    public Da vDE(Context context) {
        Da vDE = super.vDE(context);
        vDE.setGravity(16);
        vDE.setMaxWidth(Ayh.vDE(context, 150.0f));
        vDE.setTextColor(Color.parseColor("#B7B7B7"));
        vDE.setTextSize(2, 15.0f);
        vDE.setText("APP NAME");
        return vDE;
    }

    public bTR(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public bTR(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
